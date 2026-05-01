package com.dezonnov.RestaurantRating.dto;

import com.dezonnov.RestaurantRating.entity.CuisineType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record RestaurantRequestDTO(
        @NotBlank(message = "Name должен быть не пустым")
        String name,
        String description,
        @NotNull(message = "CuisineType должен быть не null")
        CuisineType cuisineType,
        @NotNull(message = "Average должен быть не null")
        @PositiveOrZero(message = "Average должен быть положительным или ноль")
        BigDecimal averageCheck
) {
}
