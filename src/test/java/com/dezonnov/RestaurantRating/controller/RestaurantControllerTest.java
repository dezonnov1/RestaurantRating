package com.dezonnov.RestaurantRating.controller;

import com.dezonnov.RestaurantRating.dto.RestaurantRequestDTO;
import com.dezonnov.RestaurantRating.dto.RestaurantResponseDTO;
import com.dezonnov.RestaurantRating.entity.CuisineType;
import com.dezonnov.RestaurantRating.exception.EntityNotFoundException;
import com.dezonnov.RestaurantRating.exception.GlobalExceptionHandler;
import com.dezonnov.RestaurantRating.service.RestaurantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class RestaurantControllerTest {

    private MockMvc mockMvc;

    @Mock
    private RestaurantService restaurantService;

    @InjectMocks
    private RestaurantController restaurantController;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(restaurantController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void getAllRestaurants_ShouldReturnList() throws Exception {
        RestaurantResponseDTO rest = new RestaurantResponseDTO(1L, "Pizza", "Desc", CuisineType.ITALIAN, BigDecimal.valueOf(100), BigDecimal.ZERO);
        when(restaurantService.findAll()).thenReturn(List.of(rest));

        mockMvc.perform(get("/api/restaurants"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Pizza"));
    }

    @Test
    void createRestaurant_WithValidData_ShouldReturn201() throws Exception {
        RestaurantRequestDTO request = new RestaurantRequestDTO("Pizza", "Desc", CuisineType.ITALIAN, BigDecimal.valueOf(100));
        RestaurantResponseDTO response = new RestaurantResponseDTO(1L, "Pizza", "Desc", CuisineType.ITALIAN, BigDecimal.valueOf(100), BigDecimal.ZERO);
        when(restaurantService.create(any(RestaurantRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/restaurants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void getRestaurantById_WhenDoesNotExist_ShouldReturn404() throws Exception {
        when(restaurantService.findById(1L)).thenThrow(new EntityNotFoundException("Not found"));

        mockMvc.perform(get("/api/restaurants/1"))
                .andExpect(status().isNotFound());
    }
}
