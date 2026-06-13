package com.ironhacklab13.ElearningPlatformApplication.service;
import com.ironhacklab13.ElearningPlatformApplication.dto.request.LoginRequest;
import com.ironhacklab13.ElearningPlatformApplication.dto.request.RegisterRequest;
import com.ironhacklab13.ElearningPlatformApplication.dto.response.AuthResponse;
public interface AuthService { AuthResponse register(RegisterRequest r); AuthResponse login(LoginRequest r); }
