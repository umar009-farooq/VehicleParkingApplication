package com.vehicleparkingsystem.auth_service.service;
import com.vehicleparkingsystem.auth_service.dto.AuthResponse;
import com.vehicleparkingsystem.auth_service.dto.LoginRequest;
import com.vehicleparkingsystem.auth_service.dto.RegisterRequest;
import com.vehicleparkingsystem.auth_service.dto.UserResponse;

import java.util.UUID;

public interface UserService {

    UserResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserResponse getUserById(UUID userId);

}