package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.dto.ReviewRequestDTO;
import com.dezonnov.RestaurantRating.dto.ReviewResponseDTO;
import com.dezonnov.RestaurantRating.exception.EntityNotFoundException;
import com.dezonnov.RestaurantRating.exception.ReviewAlreadyExistsException;
import com.dezonnov.RestaurantRating.entity.Review;
import com.dezonnov.RestaurantRating.mapper.ReviewMapper;
import com.dezonnov.RestaurantRating.repository.RestaurantRepository;
import com.dezonnov.RestaurantRating.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final RestaurantRepository restaurantRepository;
    private final ReviewMapper reviewMapper;

    public ReviewResponseDTO create(ReviewRequestDTO requestDTO) {
        Review.ReviewId id = new Review.ReviewId(requestDTO.userId(), requestDTO.restaurantId());
        if (reviewRepository.existsById(id)) {
            throw new ReviewAlreadyExistsException("Review уже существует для User ID: " + requestDTO.userId() + " и Restaurant ID: " + requestDTO.restaurantId());
        }
        Review review = reviewMapper.toEntity(requestDTO);
        Review savedReview = reviewRepository.save(review);
        recalculateRating(review.getRestaurantId());
        return reviewMapper.toDto(savedReview);
    }

    public ReviewResponseDTO update(Long userId, Long restaurantId, ReviewRequestDTO requestDTO) {
        Review.ReviewId id = new Review.ReviewId(userId, restaurantId);
        Review existingReview = reviewRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Review не найден для User ID: " + userId + " и Restaurant ID: " + restaurantId));

        reviewMapper.updateEntityFromDto(requestDTO, existingReview);
        Review updatedReview = reviewRepository.save(existingReview);

        if (!restaurantId.equals(updatedReview.getRestaurantId())) {
            recalculateRating(restaurantId);
        }
        recalculateRating(updatedReview.getRestaurantId());

        return reviewMapper.toDto(updatedReview);
    }

    public void delete(Long userId, Long restaurantId) {
        Review.ReviewId id = new Review.ReviewId(userId, restaurantId);
        if (!reviewRepository.existsById(id)) {
            throw new EntityNotFoundException("Review не найден для User ID: " + userId + " и Restaurant ID: " + restaurantId);
        }
        reviewRepository.deleteById(id);
        recalculateRating(restaurantId);
    }

    @Transactional(readOnly = true)
    public List<ReviewResponseDTO> findAll() {
        return reviewRepository.findAll().stream()
                .map(reviewMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<ReviewResponseDTO> findAll(Pageable pageable) {
        return reviewRepository.findAll(pageable)
                .map(reviewMapper::toDto);
    }

    @Transactional(readOnly = true)
    public ReviewResponseDTO findById(Long userId, Long restaurantId) {
        Review.ReviewId id = new Review.ReviewId(userId, restaurantId);
        return reviewRepository.findById(id)
                .map(reviewMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Review не найден для User ID: " + userId + " и Restaurant ID: " + restaurantId));
    }

    private void recalculateRating(Long restaurantId) {
        if (restaurantId == null) return;
        Double avg = reviewRepository.getAverageRatingForRestaurant(restaurantId);
        BigDecimal rating = avg == null ? BigDecimal.ZERO : BigDecimal.valueOf(avg).setScale(2, RoundingMode.HALF_UP);

        restaurantRepository.findById(restaurantId)
                .ifPresent(r -> r.setUserRating(rating));
    }
}
