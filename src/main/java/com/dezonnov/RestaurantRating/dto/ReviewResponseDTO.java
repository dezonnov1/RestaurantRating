package com.dezonnov.RestaurantRating.dto;

public record ReviewResponseDTO(
        Long id,
        Long userId,
        Long restaurantId,
        Integer rating,
        String reviewText
) {
}
