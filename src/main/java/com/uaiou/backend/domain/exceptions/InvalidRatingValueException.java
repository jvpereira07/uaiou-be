package com.uaiou.backend.domain.exceptions;

public class InvalidRatingValueException extends RuntimeException {
    public InvalidRatingValueException(String message) {
        super(message);
    }
}
