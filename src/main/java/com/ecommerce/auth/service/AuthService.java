package com.ecommerce.auth.service;

import com.ecommerce.auth.dto.AuthResponse;
import com.ecommerce.auth.dto.LoginRequest;
import com.ecommerce.auth.dto.SignupRequest;
import com.ecommerce.auth.util.JwtUtil;
import com.ecommerce.user.entity.Role;
import com.ecommerce.user.entity.User;
import com.ecommerce.user.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Authentication service
 * Handles user registration, login, and JWT token generation
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final ObjectMapper objectMapper;
    
    @Transactional
    public AuthResponse signup(SignupRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        
        // Validate business info for wholesaler
        if (request.getRole() == Role.WHOLESALER) {
            if (request.getBusinessInfo() == null || request.getBusinessInfo().trim().isEmpty()) {
                throw new RuntimeException("Business information is required for wholesaler registration");
            }
            // Validate JSON format
            try {
                objectMapper.readTree(request.getBusinessInfo());
            } catch (Exception e) {
                throw new RuntimeException("Invalid business information format. Must be valid JSON.");
            }
        }
        
        // Create user
        User user = User.builder()
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(request.getRole() != null ? request.getRole() : Role.BUYER)
                .businessInfo(request.getBusinessInfo())
                .phone(request.getPhone())
                .approved(request.getRole() == Role.WHOLESALER ? false : true) // Wholesalers need approval
                .suspended(false)
                .build();
        
        user = userRepository.save(user);
        
        // Generate tokens
        String accessToken = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());
        
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtUtil.getExpiration())
                .user(AuthResponse.UserInfo.builder()
                        .id(user.getId())
                        .email(user.getEmail())
                        .name(user.getName())
                        .role(user.getRole())
                        .approved(user.getApproved())
                        .build())
                .build();
    }
    
    public AuthResponse login(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        
        if (userOpt.isEmpty()) {
            log.warn("Login attempt with non-existent email: {}", request.getEmail());
            throw new RuntimeException("Invalid email or password");
        }
        
        User user = userOpt.get();
        String storedHash = user.getPasswordHash();
        
        // Debug logging (remove in production)
        log.debug("Login attempt for email: {}", request.getEmail());
        log.debug("Stored hash exists: {}", storedHash != null);
        log.debug("Stored hash format: {}", storedHash != null && storedHash.startsWith("$2a$") ? "BCrypt" : "Invalid format");
        
        if (!passwordEncoder.matches(request.getPassword(), storedHash)) {
            log.warn("Password mismatch for email: {}", request.getEmail());
            throw new RuntimeException("Invalid email or password");
        }
        
        if (user.getSuspended()) {
            throw new RuntimeException("Account is suspended. Please contact support.");
        }
        
        // Generate tokens
        String accessToken = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());
        
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtUtil.getExpiration())
                .user(AuthResponse.UserInfo.builder()
                        .id(user.getId())
                        .email(user.getEmail())
                        .name(user.getName())
                        .role(user.getRole())
                        .approved(user.getApproved())
                        .build())
                .build();
    }
}

