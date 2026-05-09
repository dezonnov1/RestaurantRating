package com.dezonnov.RestaurantRating.mapper;

import com.dezonnov.RestaurantRating.dto.RestaurantRequestDTO;
import com.dezonnov.RestaurantRating.dto.RestaurantResponseDTO;
import com.dezonnov.RestaurantRating.entity.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {
    Restaurant toEntity(RestaurantRequestDTO requestDTO);
    void updateEntityFromDto(RestaurantRequestDTO requestDTO, @MappingTarget Restaurant restaurant);
    RestaurantResponseDTO toDto(Restaurant restaurant);
}
