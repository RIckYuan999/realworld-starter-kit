package com.realworld.bff.user.dto;

import com.realworld.bff.common.MaxBytes;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** 長度上限：username、email 對應資料庫的 varchar(255)；password 是 BCrypt 的 72 bytes。 */
public record NewUser(
    @NotBlank @Size(max = 255) String username,
    @NotBlank @Email @Size(max = 255) String email,
    @NotBlank @MaxBytes(72) String password
) {
}
