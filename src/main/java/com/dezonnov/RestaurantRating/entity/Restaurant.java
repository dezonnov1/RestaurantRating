package com.dezonnov.RestaurantRating.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "restaurants")
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description; // nullable
    @Enumerated(EnumType.STRING)
    private CuisineType cuisineType; // тип кухни
    private BigDecimal averageCheck; // средний чек на человека
    @Builder.Default
    private BigDecimal userRating = BigDecimal.ZERO;
}
