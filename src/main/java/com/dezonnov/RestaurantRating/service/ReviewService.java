package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.dto.ReviewRequestDTO;
import com.dezonnov.RestaurantRating.dto.ReviewResponseDTO;
import com.dezonnov.RestaurantRating.entity.Review;
import com.dezonnov.RestaurantRating.mapper.ReviewMapper;
import com.dezonnov.RestaurantRating.repository.RestaurantRepository;
import com.dezonnov.RestaurantRating.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final RestaurantRepository restaurantRepository;
    private final ReviewMapper reviewMapper;

    public ReviewResponseDTO create(ReviewRequestDTO requestDTO) {
        Review review = reviewMapper.toEntity(requestDTO);
        Review savedReview = reviewRepository.save(review);
        recalculateRating(review.getRestaurantId());
        return reviewMapper.toDto(savedReview);
    }

    public ReviewResponseDTO update(Long id, ReviewRequestDTO requestDTO) {
        Review existingReview = reviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Review не найден ID: " + id));

        Long oldRestaurantId = existingReview.getRestaurantId();
        reviewMapper.updateEntityFromDto(requestDTO, existingReview);
        Review updatedReview = reviewRepository.save(existingReview);

        // Recalculate for old and new restaurant if it changed
        if (!Objects.equals(oldRestaurantId, updatedReview.getRestaurantId())) {
            recalculateRating(oldRestaurantId);
        }
        recalculateRating(updatedReview.getRestaurantId());

        return reviewMapper.toDto(updatedReview);
    }

    public boolean delete(Long id) {
        Review review = reviewRepository.findById(id).orElse(null);
        if (review != null && reviewRepository.remove(id)) {
            recalculateRating(review.getRestaurantId());
            return true;
        }
        return false;
    }

    public List<ReviewResponseDTO> findAll() {
        return reviewRepository.findAll().stream()
                .map(reviewMapper::toDto)
                .collect(Collectors.toList());
    }

    public ReviewResponseDTO findById(Long id) {
        return reviewRepository.findById(id)
                .map(reviewMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Review не найден ID: " + id));
    }

    private void recalculateRating(Long restaurantId) {
        if (restaurantId == null) return;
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
