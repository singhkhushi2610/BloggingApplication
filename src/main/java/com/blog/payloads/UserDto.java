package com.blog.payloads;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.validator.constraints.Email;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
	
	private String id;
	
	@NotEmpty
	@Size(min = 4, message = "Username must be min of 4 characters")
	private String name;
	
	@Email(message = "Email Address is not valid")
	private String email;
	
	@NotEmpty
	@Size(min = 3, max = 15, message = "Password must be minimum of 3 characters and maximum of 15 characters")
	@Pattern(
	    regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{3,15}$",
	    message = "Password must contain at least one letter and one number"
	)
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String password;
	
	private String about;
	
	private Set<RoleDto> roles = new HashSet<>();
	
}
