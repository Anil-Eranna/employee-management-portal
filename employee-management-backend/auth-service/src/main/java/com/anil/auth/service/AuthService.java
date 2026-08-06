package com.anil.auth.service;

import com.anil.auth.dto.request.RegisterRequest;
import com.anil.auth.dto.response.RegisterResponse;

public interface AuthService {
	
	RegisterResponse register(RegisterRequest request);

}
