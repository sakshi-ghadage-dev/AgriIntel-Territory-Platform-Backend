package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.LoginRequest;
import com.agro.agroplatform.dto.request.RegisterRequest;
import com.agro.agroplatform.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}