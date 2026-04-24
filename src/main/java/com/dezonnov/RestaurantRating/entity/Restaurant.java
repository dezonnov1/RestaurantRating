package com.dezonnov.RestaurantRating.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant {
    private Long id;
    private String name;
    private String description; // nullable
    private CuisineType cuisineType; // тип кухни
    private BigDecimal averageCheck; // средний чек на человека
    @Builder.Default
    private BigDecimal userRating = BigDecimal.ZERO;
}
