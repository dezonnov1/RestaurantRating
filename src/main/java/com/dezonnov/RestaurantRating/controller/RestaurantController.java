package com.dezonnov.RestaurantRating.controller;

import com.dezonnov.RestaurantRating.dto.RestaurantRequestDTO;
import com.dezonnov.RestaurantRating.dto.RestaurantResponseDTO;
import com.dezonnov.RestaurantRating.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
@Tag(name = "Restaurants", description = "API for managing restaurants")
public class RestaurantController {
    private final RestaurantService restaurantService;

    @Operation(summary = "Get all restaurants")
    @GetMapping
    public List<RestaurantResponseDTO> getAllRestaurants() {
        return restaurantService.findAll();
    }

    @Operation(summary = "Get restaurant by ID")
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantResponseDTO> getRestaurantById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(restaurantService.findById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Create a new restaurant")
    @PostMapping
    public ResponseEntity<RestaurantResponseDTO> createRestaurant(@Valid @RequestBody RestaurantRequestDTO requestDTO) {
        return new ResponseEntity<>(restaurantService.create(requestDTO), HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing restaurant")
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantResponseDTO> updateRestaurant(@PathVariable Long id, @Valid @RequestBody RestaurantRequestDTO requestDTO) {
        try {
            return ResponseEntity.ok(restaurantService.update(id, requestDTO));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete a restaurant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurant(@PathVariable Long id) {
        if (restaurantService.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Search restaurants by rating")
    @GetMapping("/search")
    public List<RestaurantResponseDTO> searchByRating(@RequestParam BigDecimal minRating, @RequestParam(defaultValue = "false") boolean useQuery) {
        return restaurantService.findByMinRating(minRating, useQuery);
    }
}
