package com.realworld.bff.user.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record UpdateUserRequest(@Valid @NotNull UpdateUser user) {
    public record UpdateUser(
        @Email String email,
        String password,
        String username,
        String bio,
        String image
    ) {

    }

}