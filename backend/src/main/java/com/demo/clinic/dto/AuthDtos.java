package com.demo.clinic.dto;

import com.demo.clinic.entity.Role;
import jakarta.validation.constraints.NotBlank;

public class AuthDtos {
    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}
    public record AuthResponse(String token, String username, Role role, String displayName) {}
}
