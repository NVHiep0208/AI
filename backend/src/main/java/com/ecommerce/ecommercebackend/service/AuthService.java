package com.ecommerce.ecommercebackend.service;

import com.ecommerce.ecommercebackend.dto.LoginRequest;
import com.ecommerce.ecommercebackend.dto.LoginResponse;
import com.ecommerce.ecommercebackend.entity.User;
import com.ecommerce.ecommercebackend.repository.UserRepository;
import com.ecommerce.ecommercebackend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public LoginResponse login(LoginRequest loginRequest) {
        try {
            // Validate input
            if (!loginRequest.isValid()) {
                throw new IllegalArgumentException("Invalid login credentials");
            }
            
            // Authenticate user
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
            
            if (authentication.isAuthenticated()) {
                // Generate JWT token
                String token = jwtUtil.generateToken(loginRequest.getUsername());
                
                // Get user details
                User user = userRepository.findByUsername(loginRequest.getUsername())
                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));
                
                return new LoginResponse(token, user.getUsername());
            } else {
                throw new RuntimeException("Authentication failed");
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Login failed: " + e.getMessage());
        }
    }
}
