package com.luyr.Luyr.common.exceptions.conflict;

import com.luyr.Luyr.common.exceptions.ApiConflictException;
import lombok.Getter;

@Getter
public class ClientPhoneAlreadyExistsException extends ApiConflictException {
    private final String phone;

    public ClientPhoneAlreadyExistsException(String phone) {
        super("Telefone já cadastrado: " + phone);
        this.phone = phone;
    }
}
