package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.dto.ReviewRequestDTO;
import com.dezonnov.RestaurantRating.dto.ReviewResponseDTO;
import com.dezonnov.RestaurantRating.entity.Restaurant;
import com.dezonnov.RestaurantRating.entity.Review;
import com.dezonnov.RestaurantRating.exception.EntityNotFoundException;
import com.dezonnov.RestaurantRating.exception.ReviewAlreadyExistsException;
import com.dezonnov.RestaurantRating.mapper.ReviewMapper;
import com.dezonnov.RestaurantRating.repository.RestaurantRepository;
import com.dezonnov.RestaurantRating.repository.ReviewRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

    @Mock
    private ReviewRepository reviewRepository;

    @Mock
    private RestaurantRepository restaurantRepository;

    @Mock
    private ReviewMapper reviewMapper;

    @InjectMocks
    private ReviewService reviewService;

    @Test
    void create_WhenReviewDoesNotExist_ShouldCreate() {
        ReviewRequestDTO requestDTO = new ReviewRequestDTO(1L, 1L, 5, "Good");
        Review.ReviewId id = new Review.ReviewId(1L, 1L);
        Review review = new Review();
        review.setRestaurantId(1L);
        Review savedReview = new Review();
        savedReview.setRestaurantId(1L);
        ReviewResponseDTO responseDTO = new ReviewResponseDTO(1L, 1L, 5, "Good");

        when(reviewRepository.existsById(id)).thenReturn(false);
        when(reviewMapper.toEntity(requestDTO)).thenReturn(review);
        when(reviewRepository.save(review)).thenReturn(savedReview);
        when(reviewMapper.toDto(savedReview)).thenReturn(responseDTO);
        when(reviewRepository.getAverageRatingForRestaurant(1L)).thenReturn(4.5);
        when(restaurantRepository.findById(1L)).thenReturn(Optional.of(new Restaurant()));

        ReviewResponseDTO result = reviewService.create(requestDTO);

        assertEquals(responseDTO, result);
        verify(reviewRepository).save(review);
    }

    @Test
    void create_WhenReviewAlreadyExists_ShouldThrow() {
        ReviewRequestDTO requestDTO = new ReviewRequestDTO(1L, 1L, 5, "Good");
        Review.ReviewId id = new Review.ReviewId(1L, 1L);

        when(reviewRepository.existsById(id)).thenReturn(true);

        assertThrows(ReviewAlreadyExistsException.class, () -> reviewService.create(requestDTO));
    }

    @Test
    void findById_WhenDoesNotExist_ShouldThrow() {
        Long userId = 1L;
        Long restaurantId = 1L;
        Review.ReviewId id = new Review.ReviewId(userId, restaurantId);

        when(reviewRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> reviewService.findById(userId, restaurantId));
    }

    @Test
    void delete_WhenExists_ShouldDeleteAndRecalculate() {
        Long userId = 1L;
        Long restaurantId = 1L;
        Review.ReviewId id = new Review.ReviewId(userId, restaurantId);

        when(reviewRepository.existsById(id)).thenReturn(true);
        when(reviewRepository.getAverageRatingForRestaurant(restaurantId)).thenReturn(4.0);
        when(restaurantRepository.findById(restaurantId)).thenReturn(Optional.of(new Restaurant()));

        reviewService.delete(userId, restaurantId);

        verify(reviewRepository).deleteById(id);
        verify(restaurantRepository).findById(restaurantId);
    }
}
