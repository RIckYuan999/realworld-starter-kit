package com.realworld.bff.user.dto;

import com.realworld.bff.user.User;

public record UserDto(
    String email,
    String token,
    String username,
    String bio,
    String image
) {

    public static UserDto from(User user, String token) {
        return new UserDto(user.getEmail(), token, user.getUsername(), user.getBio(), user.getImage());
    }
}
