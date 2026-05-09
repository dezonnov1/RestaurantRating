package com.dezonnov.RestaurantRating.dto;

import com.dezonnov.RestaurantRating.entity.Gender;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequestDTO(
        @NotBlank(message = "Name должен быть не пуст")
        String name,
        @NotNull(message = "Age должен быть не null")
        @Min(value = 0, message = "Age только положительный")
        Integer age,
        @NotNull(message = "Gender должен быть не null")
        Gender gender
) {
}
