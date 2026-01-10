package com.example.demo.domain.user;

public record RegisterDto(String username, String password, String email, UserRole role) {
}
