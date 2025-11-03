package com.blog.controllers;

import com.blog.payloads.UserDto;
import com.blog.services.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = UserController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.blog\\.Security\\..*" // exclude security package so Jwt beans are not scanned
        )
)
@AutoConfigureMockMvc(addFilters = false) // disable security filters for this slice test
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    private UserDto userDto;

    @BeforeEach
    void setUp() {
        userDto = new UserDto();
        userDto.setId("u1");
        userDto.setName("John Doe");
        userDto.setEmail("john@example.com");
        userDto.setPassword("password123");
    }

    @Test
    void testUpdateUser() throws Exception {
        UserDto updatedUser = new UserDto();
        updatedUser.setId("u1");
        updatedUser.setName("Updated Name");
        updatedUser.setEmail("updated@example.com");

        Mockito.when(userService.updateUser(any(UserDto.class), eq("u1")))
                .thenReturn(updatedUser);

        mockMvc.perform(put("/api/users/u1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "id": "u1",
                        "name": "Updated Name",
                        "email": "updated@example.com",
                        "password": "newPass123"
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Name"))
                .andExpect(jsonPath("$.email").value("updated@example.com"));
    }


    // Update User (invalid)
    @Test
    void testUpdateUser_InvalidInput_ShouldReturn400() throws Exception {
        UserDto invalidUser = new UserDto();
        invalidUser.setId("u1");
        invalidUser.setName("Updated Name");
        invalidUser.setEmail("updated@example.com");
        invalidUser.setPassword(""); // invalid

        mockMvc.perform(put("/api/users/u1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidUser)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.password").value("must not be empty"));
    }

    // Get all users
    @Test
    void testGetAllUsers() throws Exception {
        List<UserDto> users = Arrays.asList(userDto);
        Mockito.when(userService.getAllUsers()).thenReturn(users);

        mockMvc.perform(get("/api/users/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].email").value("john@example.com"));
    }

    // Get single user
    @Test
    void testGetUserById() throws Exception {
        Mockito.when(userService.getUserById("u1")).thenReturn(userDto);

        mockMvc.perform(get("/api/users/u1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    // Delete user
    @Test
    void testDeleteUser() throws Exception {
        Mockito.doNothing().when(userService).deleteUser("u1");

        mockMvc.perform(delete("/api/users/u1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User Deleted Successfully"));
    }
}
