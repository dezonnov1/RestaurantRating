package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.dto.UserRequestDTO;
import com.dezonnov.RestaurantRating.dto.UserResponseDTO;
import com.dezonnov.RestaurantRating.entity.User;
import com.dezonnov.RestaurantRating.mapper.UserMapper;
import com.dezonnov.RestaurantRating.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponseDTO create(UserRequestDTO requestDTO) {
        User user = userMapper.toEntity(requestDTO);
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    public UserResponseDTO update(Long id, UserRequestDTO requestDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User не найден ID: " + id));
        userMapper.updateEntityFromDto(requestDTO, existingUser);
        // UserRepository.save modifies in place in the current stub, but we'll call save anyway.
        return userMapper.toDto(userRepository.save(existingUser));
    }

    public boolean delete(Long id) {
        return userRepository.remove(id);
    }

    public List<UserResponseDTO> findAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    public UserResponseDTO findById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("User не найден id: " + id));
    }
}
