package com.realworld.bff.user.dto;

public record UserDto(
    String email,
    String token,
    String username,
    String bio,
    String image
) {
}