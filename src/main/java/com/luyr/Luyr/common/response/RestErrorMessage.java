package com.luyr.Luyr.common.response;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record RestErrorMessage(
        HttpStatus status,
        String error,
        String message,
        String path,
        LocalDateTime timestamp
) {}
