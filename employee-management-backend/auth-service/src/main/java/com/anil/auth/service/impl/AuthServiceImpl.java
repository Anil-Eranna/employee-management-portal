package com.anil.auth.service.impl;

import org.springframework.stereotype.Service;

import com.anil.auth.dto.request.RegisterRequest;
import com.anil.auth.dto.response.RegisterResponse;
import com.anil.auth.entity.User;
import com.anil.auth.enums.Role;
import com.anil.auth.mapper.UserMapper;
import com.anil.auth.repository.UserRepository;
import com.anil.auth.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {
	
	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public AuthServiceImpl(UserRepository userRepository, UserMapper userMapper) {
		
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	}

	@Override
	public RegisterResponse register(RegisterRequest request) {
		
		if(userRepository.existsByUsername(request.getUsername())) {
			throw new RuntimeException("Username already exists");
		}
		
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		User user = userMapper.toEntity(request);
		
		user.setRole(Role.EMPLOYEE);
		user.setEnabled(true);
		user.setAccountNonLocked(true);
		user.setEmailVerified(false);
		
		User savedUser = userRepository.save(user);
		
		return userMapper.toResponse(savedUser);
	}

}
