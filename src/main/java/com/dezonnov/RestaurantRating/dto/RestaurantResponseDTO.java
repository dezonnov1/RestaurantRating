package com.dezonnov.RestaurantRating.dto;

import com.dezonnov.RestaurantRating.entity.CuisineType;

import java.math.BigDecimal;

public record RestaurantResponseDTO(
        Long id,
        String name,
        String description,
        CuisineType cuisineType,
        BigDecimal averageCheck,
        BigDecimal userRating
) {
}
