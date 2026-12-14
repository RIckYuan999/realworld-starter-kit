package com.realworld.bff.common;

public class ConflictException extends RuntimeException {

    private final String field;

    public ConflictException(String field) {
        super(field + " has already been taken");
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
