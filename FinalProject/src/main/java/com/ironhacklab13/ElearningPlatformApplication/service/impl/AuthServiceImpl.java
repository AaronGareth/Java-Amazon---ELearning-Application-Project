package com.ironhacklab13.ElearningPlatformApplication.service.impl;

import com.ironhacklab13.ElearningPlatformApplication.dto.request.LoginRequest;
import com.ironhacklab13.ElearningPlatformApplication.dto.request.RegisterRequest;
import com.ironhacklab13.ElearningPlatformApplication.dto.response.AuthResponse;
import com.ironhacklab13.ElearningPlatformApplication.model.Admin;
import com.ironhacklab13.ElearningPlatformApplication.model.Instructor;
import com.ironhacklab13.ElearningPlatformApplication.model.Student;
import com.ironhacklab13.ElearningPlatformApplication.model.User;
import com.ironhacklab13.ElearningPlatformApplication.repository.UserRepository;
import com.ironhacklab13.ElearningPlatformApplication.security.JwtUtil;
import com.ironhacklab13.ElearningPlatformApplication.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserDetailsService userDetailsService;

    @Override
    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail()))
            throw new IllegalStateException("Email already registered: " + req.getEmail());

        String hashed = passwordEncoder.encode(req.getPassword());

        // Explicit type com.ironhacklab13...model.User — no ambiguity
        User user = switch (req.getRole()) {
            case INSTRUCTOR -> new Instructor(req.getName(), req.getEmail(), hashed, req.getBio(), req.getExpertise());
            case ADMIN      -> new Admin(req.getName(), req.getEmail(), hashed, "DEFAULT");
            default         -> new Student(req.getName(), req.getEmail(), hashed);
        };

        userRepository.save(user);
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        String token = jwtUtil.generateToken(userDetails);
        return new AuthResponse(token, user.getEmail(), user.getRole().name());
    }

    @Override
    public AuthResponse login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));

        UserDetails userDetails = userDetailsService.loadUserByUsername(req.getEmail());
        String token = jwtUtil.generateToken(userDetails);

        // Explicit type — avoids ambiguity with Spring Security's User class
        User user = userRepository.findByEmail(req.getEmail()).orElseThrow();
        return new AuthResponse(token, user.getEmail(), user.getRole().name());
    }
}
