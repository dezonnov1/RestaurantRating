package com.dezonnov.RestaurantRating.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ReviewRequestDTO(
        @NotNull(message = "User ID должен быть не null")
        Long userId,
        @NotNull(message = "Restaurant ID должен быть не null")
        Long restaurantId,
        @NotNull(message = "Rating должен быть не null")
        @Min(value = 1, message = "Rating должен быть больше или равен 1")
        @Max(value = 10, message = "Rating должен быть меньше или равен 10")
        Integer rating,
        String reviewText
) {
}
