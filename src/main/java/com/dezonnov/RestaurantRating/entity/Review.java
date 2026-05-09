package com.dezonnov.RestaurantRating.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reviews")
@IdClass(Review.ReviewId.class)
public class Review implements Serializable {
    @Id
    private Long guestId;
    @Id
    private Long restaurantId;

    private Integer rating;
    private String reviewText;

    @ManyToOne
    @JoinColumn(name = "guestId", insertable = false, updatable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "restaurantId", insertable = false, updatable = false)
    private Restaurant restaurant;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReviewId implements Serializable {
        private Long guestId;
        private Long restaurantId;
    }
}
