package com.blog.payloads;

import org.hibernate.validator.constraints.Email;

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
	
	private Integer id;
	
	@NotEmpty
	@Size(min = 4, message = "Username must be min of 4 characters")
	private String name;
	
	@Email(message = "Email Address is not valid")
	private String email;
	
	@NotEmpty
	@Size(min = 3, max = 10, message = "Password must be minimum of 3 characters and maximum of 4 characters")
	@Pattern(
	    regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{3,10}$",
	    message = "Password must contain at least one letter and one number"
	)
	private String password;
	
	private String about;
}
