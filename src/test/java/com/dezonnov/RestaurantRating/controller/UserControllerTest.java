package com.dezonnov.RestaurantRating.controller;

import com.dezonnov.RestaurantRating.dto.UserRequestDTO;
import com.dezonnov.RestaurantRating.dto.UserResponseDTO;
import com.dezonnov.RestaurantRating.entity.Gender;
import com.dezonnov.RestaurantRating.exception.EntityNotFoundException;
import com.dezonnov.RestaurantRating.exception.GlobalExceptionHandler;
import com.dezonnov.RestaurantRating.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(userController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void getAllUsers_ShouldReturnList() throws Exception {
        UserResponseDTO user = new UserResponseDTO(1L, "John", 25, Gender.MALE);
        when(userService.findAll()).thenReturn(List.of(user));

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("John"));
    }

    @Test
    void getUserById_WhenExists_ShouldReturnUser() throws Exception {
        UserResponseDTO user = new UserResponseDTO(1L, "John", 25, Gender.MALE);
        when(userService.findById(1L)).thenReturn(user);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));
    }

    @Test
    void getUserById_WhenDoesNotExist_ShouldReturn404() throws Exception {
        when(userService.findById(1L)).thenThrow(new EntityNotFoundException("Not found"));

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createUser_WithValidData_ShouldReturn201() throws Exception {
        UserRequestDTO request = new UserRequestDTO("John", 25, Gender.MALE);
        UserResponseDTO response = new UserResponseDTO(1L, "John", 25, Gender.MALE);
        when(userService.create(any(UserRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void deleteUser_WhenExists_ShouldReturn204() throws Exception {
        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteUser_WhenDoesNotExist_ShouldReturn404() throws Exception {
        doThrow(new EntityNotFoundException("Not found")).when(userService).delete(1L);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNotFound());
    }
}
