package com.blog.services.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.blog.entities.Role;
import com.blog.entities.User;
import com.blog.payloads.UserDto;
import com.blog.repositories.RoleRepository;
import com.blog.repositories.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepo;

    @Mock
    private RoleRepository roleRepo;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private UserDto userDto;
    private Role normalRole;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId("1");
        user.setName("Khushi");
        user.setEmail("khushi@example.com");
        user.setPassword("password");

        userDto = new UserDto();
        userDto.setId("1");
        userDto.setName("Khushi");
        userDto.setEmail("khushi@example.com");
        userDto.setPassword("password");

        normalRole = new Role();
        normalRole.setId("101");
        normalRole.setName("ROLE_USER");
    }

    @Test
    void testCreateUser() {
        // Mock mapper and roleRepo
        when(modelMapper.map(userDto, User.class)).thenReturn(user);
        when(roleRepo.findByName("ROLE_USER")).thenReturn(Optional.of(normalRole));
        when(userRepo.save(any(User.class))).thenReturn(user);
        when(modelMapper.map(user, UserDto.class)).thenReturn(userDto);

        UserDto result = userService.createUser(userDto);

        assertNotNull(result);
        assertEquals("Khushi", result.getName());
        verify(userRepo, times(1)).save(any(User.class));
    }

    @Test
    void testUpdateUser() {
        when(userRepo.findById("1")).thenReturn(Optional.of(user));
        when(userRepo.save(any(User.class))).thenReturn(user);
        when(modelMapper.map(user, UserDto.class)).thenReturn(userDto);

        UserDto updated = userService.updateUser(userDto, "1");

        assertEquals("Khushi", updated.getName());
        verify(userRepo, times(1)).save(any(User.class));
    }

    @Test
    void testGetUserById() {
        when(userRepo.findById("1")).thenReturn(Optional.of(user));
        when(modelMapper.map(user, UserDto.class)).thenReturn(userDto);

        UserDto found = userService.getUserById("1");

        assertNotNull(found);
        assertEquals("Khushi", found.getName());
    }

    @Test
    void testGetAllUsers() {
        List<User> users = List.of(user);
        when(userRepo.findAll()).thenReturn(users);
        when(modelMapper.map(user, UserDto.class)).thenReturn(userDto);

        List<UserDto> result = userService.getAllUsers();

        assertEquals(1, result.size());
        assertEquals("Khushi", result.get(0).getName());
    }

    @Test
    void testDeleteUser() {
        when(userRepo.findById("1")).thenReturn(Optional.of(user));

        userService.deleteUser("1");

        verify(userRepo, times(1)).delete(user);
    }
}
