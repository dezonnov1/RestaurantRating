package com.dezonnov.RestaurantRating.dto;

public record ReviewResponseDTO(
        Long userId,
        Long restaurantId,
        Integer rating,
        String reviewText
) {
}
