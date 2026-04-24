package com.dezonnov.RestaurantRating.entity;

import lombok.Getter;

@Getter
public enum CuisineType {
    EUROPEAN("Европейская"),
    ITALIAN("Итальянская"),
    CHINESE("Китайская"),
    JAPANESE("Японская"),
    MEXICAN("Мексиканская"),
    INDIAN("Индийская"),
    OTHER("Другая");

    private final String displayName;

    CuisineType(String displayName) {
        this.displayName = displayName;
    }

}
