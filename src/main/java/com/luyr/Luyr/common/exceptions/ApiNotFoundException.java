package com.luyr.Luyr.common.exceptions;

public abstract class ApiNotFoundException extends RuntimeException {
    public ApiNotFoundException(String message) {
        super(message);
    }
}
