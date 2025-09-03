package com.ecommerce.ecommercebackend.dto;

import jakarta.validation.constraints.NotBlank;
import com.ecommerce.ecommercebackend.common.ValidationUtils;

public class LoginRequest {
    
    @NotBlank(message = "Username is required")
    private String username;
    
    @NotBlank(message = "Password is required")
    private String password;
    
    // Constructors
    public LoginRequest() {}
    
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Getters and Setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = ValidationUtils.sanitizeInput(username);
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    // Validation method
    public boolean isValid() {
        return ValidationUtils.isValidUsername(username) && 
               ValidationUtils.isValidPassword(password);
    }
}
