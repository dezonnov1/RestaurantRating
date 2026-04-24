package com.dezonnov.RestaurantRating.entity;

import lombok.Getter;

@Getter
public enum Gender {
    MALE("Мужчина"),
    FEMALE("Женщина"),
    HELICOPTER("Вертолёт");

    private final String displayName;

    Gender(String displayName) {
        this.displayName = displayName;
    }
}
