package com.realworld.bff.user.dto;

import com.realworld.bff.common.MaxBytes;
import com.realworld.bff.common.NullOrNotBlank;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

/**
 * 所有欄位都可以不傳（null 代表不改）。
 * email、password、username 傳了就不能是空的；bio、image 傳空字串代表清空。
 * 長度上限與 NewUser 相同。
 */
public record UpdateUser(
    @NullOrNotBlank @Email @Size(max = 255) String email,
    @NullOrNotBlank @MaxBytes(72) String password,
    @NullOrNotBlank @Size(max = 255) String username,
    String bio,
    String image
) {
}
