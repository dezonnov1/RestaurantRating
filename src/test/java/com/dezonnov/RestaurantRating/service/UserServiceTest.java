package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.dto.UserRequestDTO;
import com.dezonnov.RestaurantRating.dto.UserResponseDTO;
import com.dezonnov.RestaurantRating.entity.Gender;
import com.dezonnov.RestaurantRating.entity.User;
import com.dezonnov.RestaurantRating.exception.EntityNotFoundException;
import com.dezonnov.RestaurantRating.mapper.UserMapper;
import com.dezonnov.RestaurantRating.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void create_ShouldReturnSavedUser() {
        UserRequestDTO requestDTO = new UserRequestDTO("John", 25, Gender.MALE);
        User user = new User();
        User savedUser = new User();
        UserResponseDTO responseDTO = new UserResponseDTO(1L, "John", 25, Gender.MALE);

        when(userMapper.toEntity(requestDTO)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(savedUser);
        when(userMapper.toDto(savedUser)).thenReturn(responseDTO);

        UserResponseDTO result = userService.create(requestDTO);

        assertEquals(responseDTO, result);
        verify(userRepository).save(user);
    }

    @Test
    void findById_WhenUserExists_ShouldReturnUser() {
        Long id = 1L;
        User user = new User();
        UserResponseDTO responseDTO = new UserResponseDTO(1L, "John", 25, Gender.MALE);

        when(userRepository.findById(id)).thenReturn(Optional.of(user));
        when(userMapper.toDto(user)).thenReturn(responseDTO);

        UserResponseDTO result = userService.findById(id);

        assertEquals(responseDTO, result);
    }

    @Test
    void findById_WhenUserDoesNotExist_ShouldThrowException() {
        Long id = 1L;
        when(userRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> userService.findById(id));
    }

    @Test
    void update_WhenUserExists_ShouldUpdateAndReturnUser() {
        Long id = 1L;
        UserRequestDTO requestDTO = new UserRequestDTO("Jane", 22, Gender.FEMALE);
        User existingUser = new User();
        User updatedUser = new User();
        UserResponseDTO responseDTO = new UserResponseDTO(1L, "Jane", 22, Gender.FEMALE);

        when(userRepository.findById(id)).thenReturn(Optional.of(existingUser));
        when(userRepository.save(existingUser)).thenReturn(updatedUser);
        when(userMapper.toDto(updatedUser)).thenReturn(responseDTO);

        UserResponseDTO result = userService.update(id, requestDTO);

        assertEquals(responseDTO, result);
        verify(userMapper).updateEntityFromDto(requestDTO, existingUser);
    }

    @Test
    void delete_WhenUserExists_ShouldDelete() {
        Long id = 1L;
        when(userRepository.existsById(id)).thenReturn(true);

        userService.delete(id);

        verify(userRepository).deleteById(id);
    }

    @Test
    void delete_WhenUserDoesNotExist_ShouldThrowException() {
        Long id = 1L;
        when(userRepository.existsById(id)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> userService.delete(id));
    }

    @Test
    void findAll_ShouldReturnList() {
        User user = new User();
        UserResponseDTO responseDTO = new UserResponseDTO(1L, "John", 25, Gender.MALE);

        when(userRepository.findAll()).thenReturn(List.of(user));
        when(userMapper.toDto(user)).thenReturn(responseDTO);

        List<UserResponseDTO> result = userService.findAll();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }
}
