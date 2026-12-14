package com.realworld.bff.common;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GenericErrorResponse handleConflict(ConflictException ex) {
        return GenericErrorResponse.of(ex.getField(), "has already been taken");
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public GenericErrorResponse handleInvalidCredentials(InvalidCredentialsException ex) {
        return GenericErrorResponse.of("email or password", "is invalid");
    }

    @ExceptionHandler(InvalidTokenException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public GenericErrorResponse handleInvalidToken(InvalidTokenException ex) {
        return GenericErrorResponse.of("token", "is invalid");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public GenericErrorResponse handleValidation(MethodArgumentNotValidException ex) {
        Map<String, List<String>> errors = new LinkedHashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            String field = error.getField();                          // "user.username"
            String key = field.substring(field.lastIndexOf('.') + 1); // "username"
            errors.computeIfAbsent(key, k -> new ArrayList<>()).add(toMessage(error));
        }
        return new GenericErrorResponse(errors);
    }

    private String toMessage(FieldError error) {
        return switch (error.getCode()) {
            case "NotBlank", "NotNull" -> "can't be blank";
            default -> "is invalid";
        };
    }
}