package com.blog.controllers;

import com.blog.Security.JwtTokenHelper;
import com.blog.exceptions.UnauthorizedException;
import com.blog.payloads.JwtAuthRequest;
import com.blog.payloads.JwtAuthResponse;
import com.blog.payloads.UserDto;
import com.blog.services.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = AuthController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.blog\\.Security\\..*"
        )
)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @MockBean
    private JwtTokenHelper jwtTokenHelper;

    @MockBean
    private UserDetailsService userDetailsService;

    @MockBean
    private AuthenticationManager authenticationManager;

    @Test
    void testCreateToken_Success() throws Exception {
        // Arrange
        String username = "testuser";
        String password = "password";
        String token = "mock-jwt-token";

        // Mock dependencies
        UserDetails mockUserDetails = new User(username, password, Collections.emptyList());
        Authentication mockAuthentication = mock(Authentication.class);

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(mockAuthentication);

        when(userDetailsService.loadUserByUsername(username))
                .thenReturn(mockUserDetails);

        when(jwtTokenHelper.generateToken(mockUserDetails))
                .thenReturn(token);

        // Act & Assert
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "username": "testuser",
                            "password": "password"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value(token));
    }


    // Test: Invalid credentials (should throw UnauthorizedException)
    @Test
    void testCreateToken_InvalidCredentials_ShouldReturnUnauthorized() throws Exception {
        Mockito.doThrow(new BadCredentialsException("Invalid"))
                .when(authenticationManager)
                .authenticate(any(UsernamePasswordAuthenticationToken.class));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "username": "wronguser",
                                    "password": "wrongpass"
                                }
                                """))
                .andExpect(status().isUnauthorized());
    }

    // Test: Successful user registration
    @Test
    void testRegisterUser_Success() throws Exception {
        UserDto inputUser = new UserDto();
        inputUser.setName("John Doe");
        inputUser.setEmail("john@example.com");
        inputUser.setPassword("pass123");

        UserDto savedUser = new UserDto();
        savedUser.setId("u1");
        savedUser.setName("John Doe");
        savedUser.setEmail("john@example.com");

        when(userService.registerNewUser(any(UserDto.class)))
                .thenReturn(savedUser);

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "John Doe",
                                    "email": "john@example.com",
                                    "password": "pass123"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john@example.com"));
    }
}
