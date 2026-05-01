package com.dezonnov.RestaurantRating.config;

import com.dezonnov.RestaurantRating.dto.*;
import com.dezonnov.RestaurantRating.entity.CuisineType;
import com.dezonnov.RestaurantRating.entity.Gender;
import com.dezonnov.RestaurantRating.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final UserService userService;
    private final RestaurantService restaurantService;
    private final ReviewService reviewService;

    @Override
    public void run(String... args) {
        UserResponseDTO u1 = userService.create(new UserRequestDTO("Анна", 28, Gender.FEMALE));
        UserResponseDTO u2 = userService.create(new UserRequestDTO("Михаил", 35, Gender.MALE));
        UserResponseDTO u3 = userService.create(new UserRequestDTO("Аноним", 42, Gender.MALE));

        RestaurantResponseDTO r1 = restaurantService.create(new RestaurantRequestDTO(
                "La Piazza",
                "Аутентичная итальянская кухня",
                CuisineType.ITALIAN,
                new BigDecimal("2500.00")
        ));

        RestaurantResponseDTO r2 = restaurantService.create(new RestaurantRequestDTO(
                "Dragon Wok",
                null,
                CuisineType.CHINESE,
                new BigDecimal("1800.00")
        ));

        reviewService.create(new ReviewRequestDTO(u1.id(), r1.id(), 10, "Отличная паста!"));
        reviewService.create(new ReviewRequestDTO(u2.id(), r1.id(), 7, "Хорошо, но дороговато"));
        reviewService.create(new ReviewRequestDTO(u3.id(), r2.id(), 5, null));

        restaurantService.findAll().forEach(r ->
                log.info(String.format("%s (%s): рейтинг %.2f, средний чек: %s руб.",
                        r.name(),
                        r.cuisineType().getDisplayName(),
                        r.userRating(),
                        r.averageCheck()))
        );

        reviewService.findAll().forEach(review ->
                log.info(String.format("Пользователь №%d -> Ресторан #%d: %d/10 %s",
                        review.userId(),
                        review.restaurantId(),
                        review.rating(),
                        review.reviewText() != null ? "\"" + review.reviewText() + "\"" : ""))
        );
    }
}
