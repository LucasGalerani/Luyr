package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import lombok.Getter;

@Getter
public class ClientCpfNotFoundException extends ApiNotFoundException {
    private final String cpf;

    public ClientCpfNotFoundException(String cpf) {
        super("Cliente com CPF " + cpf + " não foi encontrado.");
        this.cpf = cpf;
    }
}
