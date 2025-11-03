package com.blog.services;

import java.util.List;

import com.blog.payloads.UserDto;

public interface UserService {
	
	UserDto registerNewUser(UserDto userDto);
	
	UserDto createUser(UserDto user);
	UserDto updateUser(UserDto user, String id);
	UserDto getUserById(String user);
	List<UserDto> getAllUsers();
	void deleteUser(String userId);
	
}
