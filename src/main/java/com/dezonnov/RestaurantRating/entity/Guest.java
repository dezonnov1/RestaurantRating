package com.dezonnov.RestaurantRating.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Guest {
    private Long id;
    private String name; // nullable
    private Integer age;
    private Gender gender;
}
