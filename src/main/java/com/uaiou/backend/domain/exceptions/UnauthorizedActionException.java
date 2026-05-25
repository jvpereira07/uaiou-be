package com.uaiou.backend.domain.exceptions;

public class UnauthorizedActionException extends DomainException {

    public UnauthorizedActionException(String message) {
        super(message);
    }
}
