package com.uaiou.backend.domain.exceptions;

public class NullFieldException extends ValidationException {

    public NullFieldException(String fieldName) {
        super("Error: " + fieldName + " cannot be null.");
    }
}