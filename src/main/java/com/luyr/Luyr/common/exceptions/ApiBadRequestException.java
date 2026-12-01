package com.luyr.Luyr.common.exceptions;

public abstract class ApiBadRequestException extends RuntimeException {
    public ApiBadRequestException(String message) {
        super(message);
    }
}
