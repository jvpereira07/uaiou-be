package com.uaiou.backend.domain.exceptions;

public class BlankFieldException extends ValidationException {

    public BlankFieldException(String fieldName) {
        super("Error: " + fieldName + " cannot be blank.");
    }
}