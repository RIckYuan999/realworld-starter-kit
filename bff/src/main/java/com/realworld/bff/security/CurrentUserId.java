package com.realworld.bff.security;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 標在 controller 的 Long 參數上，取得目前登入者的 user id。
 * 沒帶 token 的請求（可匿名存取的端點）會拿到 null。
 */
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface CurrentUserId {
}
