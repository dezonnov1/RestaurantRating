package com.dezonnov.RestaurantRating.mapper;

import com.dezonnov.RestaurantRating.dto.ReviewRequestDTO;
import com.dezonnov.RestaurantRating.dto.ReviewResponseDTO;
import com.dezonnov.RestaurantRating.entity.Review;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    Review toEntity(ReviewRequestDTO requestDTO);
    void updateEntityFromDto(ReviewRequestDTO requestDTO, @MappingTarget Review review);
    ReviewResponseDTO toDto(Review review);
}
