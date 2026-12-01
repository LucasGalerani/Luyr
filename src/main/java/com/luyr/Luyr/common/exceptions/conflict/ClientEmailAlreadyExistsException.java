package com.luyr.Luyr.common.exceptions.conflict;

import com.luyr.Luyr.common.exceptions.ApiConflictException;

public class ClientEmailAlreadyExistsException extends ApiConflictException {
    private final String email;

    public ClientEmailAlreadyExistsException(String email) {
        super("E-mail já cadastrado: " + email);
        this.email = email;
    }
}
