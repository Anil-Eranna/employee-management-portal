package com.anil.auth.mapper;

import org.springframework.stereotype.Component;

import com.anil.auth.dto.request.RegisterRequest;
import com.anil.auth.dto.response.RegisterResponse;
import com.anil.auth.entity.User;

@Component
public class UserMapper {
	
	public User toEntity(RegisterRequest request) {
		
		User user = new User();
		
		user.setUsername(request.getUsername());
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		
		return user;
	}
	
	public RegisterResponse toResponse(User user) {
		
		RegisterResponse response = new RegisterResponse();
		
		response.setId(user.getId());
		response.setUsername(user.getUsername());
		response.setEmail(user.getEmail());
		response.setRole(user.getRole());
		response.setEnabled(user.getEnabled());
		response.setEmailVerified(user.getEmailVerified());
		response.setCreatedAt(user.getCreatedAt());
		
		return response;
	}

}
