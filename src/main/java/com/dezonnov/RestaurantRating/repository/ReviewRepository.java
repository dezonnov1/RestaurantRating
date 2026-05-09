package com.dezonnov.RestaurantRating.repository;

import com.dezonnov.RestaurantRating.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Review.ReviewId> {
    Page<Review> findAll(Pageable pageable);

    @Query("SELECT AVG(CAST(r.rating AS double)) FROM Review r WHERE r.restaurantId = :restaurantId")
    Double getAverageRatingForRestaurant(@Param("restaurantId") Long restaurantId);
}
