package com.realworld.bff.common;

import java.util.List;
import java.util.Map;

public record GenericErrorResponse(Map<String, List<String>> errors) {

    public static GenericErrorResponse of(String key, String message) {
        return new GenericErrorResponse(Map.of(key, List.of(message)));
    }
}