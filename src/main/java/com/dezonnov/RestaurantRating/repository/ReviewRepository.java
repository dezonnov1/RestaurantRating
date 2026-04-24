package com.dezonnov.RestaurantRating.repository;

import com.dezonnov.RestaurantRating.entity.Review;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ReviewRepository {
    private final List<Review> reviews = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1L);

    public Review save(Review review) {
        if (review.getId() == null) {
            review.setId(nextId.getAndIncrement());
        }
        reviews.add(review);
        return review;
    }

    public boolean remove(Long id) {
        return reviews.removeIf(r -> r.getId().equals(id));
    }

    public List<Review> findAll() {
        return new ArrayList<>(reviews);
    }

    public Optional<Review> findById(Long id) {
        return reviews.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }
}
