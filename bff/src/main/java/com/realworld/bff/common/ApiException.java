package com.realworld.bff.common;

import org.springframework.http.HttpStatus;

/**
 * 所有會回給 client 的業務錯誤都用這一個例外表達。
 * 回應固定是 {"errors": {key: [detail]}}，狀態碼由 status 決定。
 */
public class ApiException extends RuntimeException {

    private final HttpStatus status;
    private final String key;
    private final String detail;

    public ApiException(HttpStatus status, String key, String detail) {
        super(key + " " + detail);
        this.status = status;
        this.key = key;
        this.detail = detail;
    }

    public static ApiException conflict(String field) {
        return new ApiException(HttpStatus.CONFLICT, field, "has already been taken");
    }

    public static ApiException notFound(String resource) {
        return new ApiException(HttpStatus.NOT_FOUND, resource, "not found");
    }

    public static ApiException invalidCredentials() {
        return new ApiException(HttpStatus.UNAUTHORIZED, "email or password", "is invalid");
    }

    public static ApiException invalidToken() {
        return new ApiException(HttpStatus.UNAUTHORIZED, "token", "is invalid");
    }

    public static ApiException unprocessable(String key, String detail) {
        return new ApiException(HttpStatus.UNPROCESSABLE_CONTENT, key, detail);
    }

    public static ApiException forbidden(String resource) {
        return new ApiException(HttpStatus.FORBIDDEN, resource, "forbidden");
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getKey() {
        return key;
    }

    public String getDetail() {
        return detail;
    }
}
