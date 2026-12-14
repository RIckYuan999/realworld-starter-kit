package com.realworld.bff.user.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequest(@Valid @NotNull Register user) {
    public record Register(
        @NotBlank String username,
        @NotBlank @Email String email,
        @NotBlank String password
    ) {
        
    }
}
