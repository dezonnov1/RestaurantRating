package com.dezonnov.RestaurantRating.mapper;

import com.dezonnov.RestaurantRating.dto.UserRequestDTO;
import com.dezonnov.RestaurantRating.dto.UserResponseDTO;
import com.dezonnov.RestaurantRating.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequestDTO requestDTO);
    void updateEntityFromDto(UserRequestDTO requestDTO, @MappingTarget User user);
    UserResponseDTO toDto(User user);
}
