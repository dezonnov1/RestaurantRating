package com.dezonnov.RestaurantRating.controller;

import com.dezonnov.RestaurantRating.dto.ReviewRequestDTO;
import com.dezonnov.RestaurantRating.dto.ReviewResponseDTO;
import com.dezonnov.RestaurantRating.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Tag(name = "Reviews", description = "API for managing restaurant reviews")
public class ReviewController {
    private final ReviewService reviewService;

    @Operation(summary = "Get all reviews")
    @GetMapping
    public List<ReviewResponseDTO> getAllReviews() {
        return reviewService.findAll();
    }

    @Operation(summary = "Get reviews with pagination and sorting")
    @GetMapping("/paged")
    public Page<ReviewResponseDTO> getReviewsPaged(Pageable pageable) {
        return reviewService.findAll(pageable);
    }

    @Operation(summary = "Get review by User ID and Restaurant ID")
    @GetMapping("/{userId}/{restaurantId}")
    public ResponseEntity<ReviewResponseDTO> getReviewById(@PathVariable Long userId, @PathVariable Long restaurantId) {
        try {
            return ResponseEntity.ok(reviewService.findById(userId, restaurantId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Create a new review")
    @PostMapping
    public ResponseEntity<ReviewResponseDTO> createReview(@Valid @RequestBody ReviewRequestDTO requestDTO) {
        try {
            return new ResponseEntity<>(reviewService.create(requestDTO), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Update an existing review")
    @PutMapping("/{userId}/{restaurantId}")
    public ResponseEntity<ReviewResponseDTO> updateReview(
            @PathVariable Long userId,
            @PathVariable Long restaurantId,
            @Valid @RequestBody ReviewRequestDTO requestDTO) {
        try {
            return ResponseEntity.ok(reviewService.update(userId, restaurantId, requestDTO));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete a review")
    @DeleteMapping("/{userId}/{restaurantId}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long userId, @PathVariable Long restaurantId) {
        if (reviewService.delete(userId, restaurantId)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
