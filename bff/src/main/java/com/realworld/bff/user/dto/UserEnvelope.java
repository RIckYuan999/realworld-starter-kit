package com.realworld.bff.user.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * spec 裡所有 {"user": ...} 的外層，請求與回應共用。
 */
public record UserEnvelope<T>(@Valid @NotNull T user) {
}
