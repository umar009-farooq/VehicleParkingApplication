package com.vehicleparkingsystem.auth_service.controller;

import com.vehicleparkingsystem.auth_service.dto.AuthResponse;
import com.vehicleparkingsystem.auth_service.dto.LoginRequest;
import com.vehicleparkingsystem.auth_service.dto.RegisterRequest;
import com.vehicleparkingsystem.auth_service.dto.UserResponse;
import com.vehicleparkingsystem.auth_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest request){
        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return userService.login(request);
    }

    @GetMapping("/users/{id}")
    public UserResponse getUserById(@PathVariable String id){
        return userService.getUserById(UUID.fromString(id));
    }
}