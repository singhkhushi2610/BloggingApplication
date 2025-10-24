package com.blog.services.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.blog.exceptions.*;
import com.blog.config.AppConstants;
import com.blog.entities.Role;
import com.blog.entities.User;
import com.blog.payloads.RoleDto;
import com.blog.payloads.UserDto;
import com.blog.repositories.RoleRepository;
import com.blog.repositories.UserRepository;
import com.blog.services.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private RoleRepository roleRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public UserDto createUser(UserDto userDto) {
		User user = this.dtoToUser(userDto);
		Role userRole = roleRepo.findByName("ROLE_USER").orElseThrow(
			    () -> new RuntimeException("Default role not found")
			);
		user.setRoles(Set.of(userRole));
		User savedUser = this.userRepo.save(user);
		return this.userToDto(savedUser);
	}

	@Override
	public UserDto updateUser(UserDto userDto, String userId) {
		User user = this.userRepo.findById(userId).orElseThrow(
				() -> new ResourceNotFoundException(
						"User", "Id", userId));
		
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setAbout(userDto.getAbout());
		
		User updatedUser = this.userRepo.save(user);
		UserDto updatedUserDto = this.userToDto(updatedUser);
		return updatedUserDto;
	}

	@Override
	public UserDto getUserById(String userId) {
		User user = this.userRepo.findById(userId).orElseThrow(
				() -> new ResourceNotFoundException(
						"User", "Id", userId));
		return this.userToDto(user);
	}

	@Override
	public List<UserDto> getAllUsers() {
		List<User> users = this.userRepo.findAll();
		List<UserDto> userDtos = users.stream().map(user -> this.userToDto(user)).
			collect(Collectors.toList());
		
		return userDtos;
	}

	@Override
	public void deleteUser(String userId) {
		User user = userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));

		
		user.getRoles().clear();
		userRepo.save(user); 

		
		userRepo.delete(user);
	}

	
	private User dtoToUser(UserDto userDto) {
		
		User user = this.modelMapper.map(userDto, User.class);
		
//		User user = new User();
//		user.setId(userDto.getId());
//		user.setName(userDto.getName());
//		user.setEmail(userDto.getEmail());
//		user.setPassword(userDto.getPassword());
//		user.setAbout(userDto.getAbout());
		
		return user;
	}
	
	private UserDto userToDto(User user) {
		UserDto userDto = this.modelMapper.map(user, UserDto.class);
		return userDto;
	}
	
	@Override
	public UserDto registerNewUser(UserDto userDto) {
	    User user = this.modelMapper.map(userDto, User.class);
	    user.setPassword(this.passwordEncoder.encode(user.getPassword()));

	    Role role = this.roleRepo.findById(AppConstants.USER)
	            .orElseThrow(() -> new RuntimeException("Default role not found"));

	    user.getRoles().add(role);

	    User newUser = this.userRepo.save(user);

	    UserDto userDtoResponse = this.modelMapper.map(newUser, UserDto.class);

	    Set<RoleDto> roleDtos = newUser.getRoles()
	            .stream()
	            .map(r -> this.modelMapper.map(r, RoleDto.class))
	            .collect(Collectors.toSet());

	    userDtoResponse.setRoles(roleDtos);

	    return userDtoResponse;
	}

	
}
