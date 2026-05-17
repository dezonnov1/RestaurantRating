package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.dto.RestaurantRequestDTO;
import com.dezonnov.RestaurantRating.dto.RestaurantResponseDTO;
import com.dezonnov.RestaurantRating.exception.EntityNotFoundException;
import com.dezonnov.RestaurantRating.entity.Restaurant;
import com.dezonnov.RestaurantRating.mapper.RestaurantMapper;
import com.dezonnov.RestaurantRating.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper restaurantMapper;

    public RestaurantResponseDTO create(RestaurantRequestDTO requestDTO) {
        Restaurant restaurant = restaurantMapper.toEntity(requestDTO);
        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        return restaurantMapper.toDto(savedRestaurant);
    }

    public RestaurantResponseDTO update(Long id, RestaurantRequestDTO requestDTO) {
        Restaurant existingRestaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Restaurant не найден ID: " + id));
        restaurantMapper.updateEntityFromDto(requestDTO, existingRestaurant);
        return restaurantMapper.toDto(restaurantRepository.save(existingRestaurant));
    }

    public void delete(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new EntityNotFoundException("Restaurant не найден ID: " + id);
        }
        restaurantRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<RestaurantResponseDTO> findAll() {
        return restaurantRepository.findAll().stream()
                .map(restaurantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public RestaurantResponseDTO findById(Long id) {
        return restaurantRepository.findById(id)
                .map(restaurantMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Restaurant не найден ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantResponseDTO> findByMinRating(BigDecimal minRating, boolean useQuery) {
        List<Restaurant> restaurants = useQuery
                ? restaurantRepository.findByRatingAbove(minRating)
                : restaurantRepository.findByUserRatingGreaterThanEqual(minRating);
        return restaurants.stream()
                .map(restaurantMapper::toDto)
                .collect(Collectors.toList());
    }
}
