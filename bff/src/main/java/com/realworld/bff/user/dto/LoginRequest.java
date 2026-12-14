package com.realworld.bff.user.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LoginRequest(@Valid @NotNull Login user) {
    public record Login(
        @NotBlank @Email String email,
        @NotBlank String password
    ) {
        
    }

}
