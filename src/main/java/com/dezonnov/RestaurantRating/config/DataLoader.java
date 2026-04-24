package com.dezonnov.RestaurantRating.config;

import com.dezonnov.RestaurantRating.entity.*;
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

    private final GuestService guestService;
    private final RestaurantService restaurantService;
    private final ReviewService reviewService;

    @Override
    public void run(String... args) {
        // Создаём посетителей
        Guest v1 = guestService.save(Guest.builder()
                .name("Анна")
                .age(28)
                .gender(Gender.FEMALE)
                .build());

        Guest v2 = guestService.save(Guest.builder()
                .name("Михаил")
                .age(35)
                .gender(Gender.MALE)
                .build());

        Guest v3 = guestService.save(Guest.builder()
                .name(null) // Анонимный отзыв
                .age(42)
                .gender(Gender.MALE)
                .build());

        // Создаём рестораны
        Restaurant r1 = restaurantService.save(Restaurant.builder()
                .name("La Piazza")
                .description("Аутентичная итальянская кухня")
                .cuisineType(CuisineType.ITALIAN)
                .averageCheck(new BigDecimal("2500.00"))
                .build());

        Restaurant r2 = restaurantService.save(Restaurant.builder()
                .name("Dragon Wok")
                .description(null)
                .cuisineType(CuisineType.CHINESE)
                .averageCheck(new BigDecimal("1800.00"))
                .build());

        // Добавляем оценки
        reviewService.save(Review.builder()
                .guestId(v1.getId())
                .restaurantId(r1.getId())
                .rating(10)
                .reviewText("Отличная паста!")
                .build());

        reviewService.save(Review.builder()
                .guestId(v2.getId())
                .restaurantId(r1.getId())
                .rating(7)
                .reviewText("Хорошо, но дороговато")
                .build());

        reviewService.save(Review.builder()
                .guestId(v3.getId())
                .restaurantId(r2.getId())
                .rating(5)
                .reviewText(null)
                .build());

        // Выводим результаты для проверки
        restaurantService.findAll().forEach(r ->
                log.info(String.format("%s (%s): рейтинг %.2f, средний чек: %s руб.",
                        r.getName(),
                        r.getCuisineType().getDisplayName(),
                        r.getUserRating(),
                        r.getAverageCheck()))
        );

        reviewService.findAll().forEach(review ->
                log.info(String.format("Посетитель №%d -> Ресторан #%d: %d/10 %s",
                        review.getGuestId(),
                        review.getRestaurantId(),
                        review.getRating(),
                        review.getReviewText() != null ? "\"" + review.getReviewText() + "\"" : ""))
        );
    }
}
