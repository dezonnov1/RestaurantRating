package com.dezonnov.RestaurantRating.repository;

import com.dezonnov.RestaurantRating.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    List<Restaurant> findByUserRatingGreaterThanEqual(BigDecimal rating);

    @Query("SELECT r FROM Restaurant r WHERE r.userRating >= :rating")
    List<Restaurant> findByRatingAbove(@Param("rating") BigDecimal rating);
}
