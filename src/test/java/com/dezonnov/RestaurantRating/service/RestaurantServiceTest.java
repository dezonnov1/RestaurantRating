package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.dto.RestaurantRequestDTO;
import com.dezonnov.RestaurantRating.dto.RestaurantResponseDTO;
import com.dezonnov.RestaurantRating.entity.CuisineType;
import com.dezonnov.RestaurantRating.entity.Restaurant;
import com.dezonnov.RestaurantRating.exception.EntityNotFoundException;
import com.dezonnov.RestaurantRating.mapper.RestaurantMapper;
import com.dezonnov.RestaurantRating.repository.RestaurantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RestaurantServiceTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @Mock
    private RestaurantMapper restaurantMapper;

    @InjectMocks
    private RestaurantService restaurantService;

    @Test
    void create_ShouldReturnSavedRestaurant() {
        RestaurantRequestDTO requestDTO = new RestaurantRequestDTO("Pizza Place", "Best pizza", CuisineType.ITALIAN, BigDecimal.valueOf(100));
        Restaurant restaurant = new Restaurant();
        Restaurant savedRestaurant = new Restaurant();
        RestaurantResponseDTO responseDTO = new RestaurantResponseDTO(1L, "Pizza Place", "Best pizza", CuisineType.ITALIAN, BigDecimal.valueOf(100), BigDecimal.ZERO);

        when(restaurantMapper.toEntity(requestDTO)).thenReturn(restaurant);
        when(restaurantRepository.save(restaurant)).thenReturn(savedRestaurant);
        when(restaurantMapper.toDto(savedRestaurant)).thenReturn(responseDTO);

        RestaurantResponseDTO result = restaurantService.create(requestDTO);

        assertEquals(responseDTO, result);
    }

    @Test
    void findById_WhenExists_ShouldReturnDto() {
        Long id = 1L;
        Restaurant restaurant = new Restaurant();
        RestaurantResponseDTO responseDTO = new RestaurantResponseDTO(1L, "Pizza Place", "Best pizza", CuisineType.ITALIAN, BigDecimal.valueOf(100), BigDecimal.ZERO);

        when(restaurantRepository.findById(id)).thenReturn(Optional.of(restaurant));
        when(restaurantMapper.toDto(restaurant)).thenReturn(responseDTO);

        RestaurantResponseDTO result = restaurantService.findById(id);

        assertEquals(responseDTO, result);
    }

    @Test
    void findById_WhenDoesNotExist_ShouldThrow() {
        Long id = 1L;
        when(restaurantRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> restaurantService.findById(id));
    }

    @Test
    void delete_WhenExists_ShouldDelete() {
        Long id = 1L;
        when(restaurantRepository.existsById(id)).thenReturn(true);

        restaurantService.delete(id);

        verify(restaurantRepository).deleteById(id);
    }

    @Test
    void findByMinRating_ShouldReturnList() {
        BigDecimal minRating = BigDecimal.valueOf(4.0);
        Restaurant restaurant = new Restaurant();
        RestaurantResponseDTO responseDTO = new RestaurantResponseDTO(1L, "Pizza Place", "Best pizza", CuisineType.ITALIAN, BigDecimal.valueOf(100), BigDecimal.valueOf(4.2));

        when(restaurantRepository.findByUserRatingGreaterThanEqual(minRating)).thenReturn(List.of(restaurant));
        when(restaurantMapper.toDto(restaurant)).thenReturn(responseDTO);

        List<RestaurantResponseDTO> result = restaurantService.findByMinRating(minRating, false);

        assertEquals(1, result.size());
    }
}
