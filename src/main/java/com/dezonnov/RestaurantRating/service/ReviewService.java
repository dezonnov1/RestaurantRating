package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.entity.Review;
import com.dezonnov.RestaurantRating.repository.ReviewRepository;
import com.dezonnov.RestaurantRating.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final RestaurantRepository restaurantRepository;
    private final RestaurantService restaurantService;

    public Review save(Review review) {
        if (review.getRating() < 1 || review.getRating() > 10) {
            throw new IllegalArgumentException("Рейтинг должен быть от 1 до 10");
        }
        Review savedReview = reviewRepository.save(review);
        recalculateRating(review.getRestaurantId());
        return savedReview;
    }

    public boolean remove(Long id) {
        Review review = reviewRepository.findById(id).orElse(null);
        if (review != null && reviewRepository.remove(id)) {
            recalculateRating(review.getRestaurantId());
            return true;
        }
        return false;
    }

    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    /**
     * Пересчитывает средний рейтинг ресторана на основе всех его оценок
     */
    private void recalculateRating(Long restaurantId) {
        List<Review> reviews = reviewRepository.findAll().stream()
                .filter(r -> Objects.equals(r.getRestaurantId(), restaurantId))
                .toList();

        BigDecimal avg = reviews.isEmpty() ? BigDecimal.ZERO
                : reviews.stream()
                .map(Review::getRating)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(reviews.size()), 2, RoundingMode.HALF_UP);

        restaurantRepository.findById(restaurantId)
                .ifPresent(r -> r.setUserRating(avg));
    }
}
