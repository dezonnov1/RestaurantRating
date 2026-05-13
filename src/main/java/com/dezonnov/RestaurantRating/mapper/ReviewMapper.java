package com.dezonnov.RestaurantRating.mapper;

import com.dezonnov.RestaurantRating.dto.ReviewRequestDTO;
import com.dezonnov.RestaurantRating.dto.ReviewResponseDTO;
import com.dezonnov.RestaurantRating.entity.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    @Mapping(source = "userId", target = "guestId")
    Review toEntity(ReviewRequestDTO requestDTO);

    @Mapping(source = "userId", target = "guestId")
    void updateEntityFromDto(ReviewRequestDTO requestDTO, @MappingTarget Review review);

    @Mapping(source = "guestId", target = "userId")
    ReviewResponseDTO toDto(Review review);
}
