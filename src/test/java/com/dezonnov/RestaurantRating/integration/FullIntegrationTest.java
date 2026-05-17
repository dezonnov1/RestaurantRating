package com.dezonnov.RestaurantRating.integration;

import com.dezonnov.RestaurantRating.dto.UserRequestDTO;
import com.dezonnov.RestaurantRating.dto.UserResponseDTO;
import com.dezonnov.RestaurantRating.entity.*;
import com.dezonnov.RestaurantRating.repository.RestaurantRepository;
import com.dezonnov.RestaurantRating.repository.ReviewRepository;
import com.dezonnov.RestaurantRating.repository.UserRepository;
import com.dezonnov.RestaurantRating.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@Transactional
class FullIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserService userService;

    @Test
    void userRepository_ShouldWork() {
        User user = userRepository.save(User.builder().name("RepoUser").age(20).gender(Gender.MALE).build());
        assertNotNull(user.getId());
    }

    @Test
    void restaurantRepository_ShouldWork() {
        Restaurant rest = restaurantRepository.save(Restaurant.builder()
                .name("RepoRest")
                .cuisineType(CuisineType.ITALIAN)
                .averageCheck(BigDecimal.TEN)
                .build());
        assertNotNull(rest.getId());
    }

    @Test
    void reviewRepository_ShouldWork() {
        User user = userRepository.save(User.builder().name("U").age(20).gender(Gender.MALE).build());
        Restaurant rest = restaurantRepository.save(Restaurant.builder().name("R").cuisineType(CuisineType.OTHER).averageCheck(BigDecimal.ONE).build());
        Review review = reviewRepository.save(Review.builder().guestId(user.getId()).restaurantId(rest.getId()).rating(5).build());
        assertTrue(reviewRepository.existsById(new Review.ReviewId(user.getId(), rest.getId())));
    }

    @Test
    void userService_ShouldWork() {
        UserRequestDTO request = new UserRequestDTO("ServiceUser", 30, Gender.MALE);
        UserResponseDTO response = userService.create(request);
        assertNotNull(response.id());
        assertEquals("ServiceUser", userService.findById(response.id()).name());
    }
}
