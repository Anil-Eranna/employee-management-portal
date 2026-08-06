package com.anil.auth.dto.response;

import java.time.LocalDateTime;

import com.anil.auth.enums.Role;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterResponse {
	
	private Long id;
	
	private String username;
	
	private String email;
	
	private Role role;
	
	private Boolean enabled;
	
	private Boolean emailVerified;
	
	private LocalDateTime createdAt;

}
