package com.luyr.Luyr.common.exceptions.conflict;

import com.luyr.Luyr.common.exceptions.ApiConflictException;
import lombok.Getter;

@Getter
public class ClientCpfAlreadyExistsException extends ApiConflictException {
    private final String cpf;

    public ClientCpfAlreadyExistsException(String cpf) {
        super("CPF já está cadastrado: " + cpf);
        this.cpf = cpf;
    }
}
