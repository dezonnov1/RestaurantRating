package com.dezonnov.RestaurantRating.dto;

import com.dezonnov.RestaurantRating.entity.Gender;

public record UserResponseDTO(
        Long id,
        String name,
        Integer age,
        Gender gender
) {
}
