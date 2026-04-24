package com.dezonnov.RestaurantRating.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review {
    private Long id;
    private Long guestId;
    private Long restaurantId;
    private Integer rating; // от 1 до 10
    private String reviewText; // nullable
}
