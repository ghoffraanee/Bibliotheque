package com.bibliotheque.dto;

import com.bibliotheque.entity.Role;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String email;
    private Role role;
    private String message;
    
    public AuthResponse(String token, String email, Role role, String message) {
        this.token = token;
        this.email = email;
        this.role = role;
        this.message = message;
    }
}