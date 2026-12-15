package com.realworld.bff.common;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<GenericErrorResponse> handleApi(ApiException ex) {
        return ResponseEntity.status(ex.getStatus())
                .body(GenericErrorResponse.of(ex.getKey(), ex.getDetail()));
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

    /** JSON 格式錯誤、型別對不上，或根本沒帶 body。 */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public GenericErrorResponse handleUnreadableBody(HttpMessageNotReadableException ex) {
        // key 不用 "body"，因為 article 有一個欄位就叫 body
        return GenericErrorResponse.of("request body", "is invalid");
    }

    /**
     * 其餘沒有專屬 handler 的例外。
     * 少了這個，Spring 會把請求轉發到 /error，而 /error 需要登入，
     * 匿名請求不管原本是什麼錯，都會變成誤導人的 401 token is missing。
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<GenericErrorResponse> handleOther(Exception ex) {
        // Spring MVC 自己的請求錯誤（405、415、404…）已經帶著正確的狀態碼，照用
        if (ex instanceof ErrorResponse error && error.getStatusCode().is4xxClientError()) {
            HttpStatus status = HttpStatus.valueOf(error.getStatusCode().value());
            return ResponseEntity.status(status)
                    .headers(error.getHeaders())
                    .body(GenericErrorResponse.of("request", status.getReasonPhrase().toLowerCase()));
        }

        // 真正沒預期到的錯誤：細節只寫進 log，不回給 client
        log.error("Unhandled exception", ex);
        return ResponseEntity.internalServerError()
                .body(GenericErrorResponse.of("server", "internal error"));
    }

    private String toMessage(FieldError error) {
        return switch (error.getCode()) {
            case "NotBlank", "NotNull", "NullOrNotBlank" -> "can't be blank";
            case "Size", "MaxBytes" -> "is too long"; // @Size 目前只用來限制上限
            default -> "is invalid";
        };
    }
}
