package com.realworld.bff.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginUser(
    @NotBlank @Email String email,
    @NotBlank String password
) {
}
