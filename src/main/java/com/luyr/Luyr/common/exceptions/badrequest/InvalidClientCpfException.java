package com.luyr.Luyr.common.exceptions.badrequest;

import com.luyr.Luyr.common.exceptions.ApiBadRequestException;
import lombok.Getter;

@Getter
public class InvalidClientCpfException extends ApiBadRequestException {
    private final String cpf;

    public InvalidClientCpfException(String cpf) {
        super("CPF Inválido: " + cpf);
        this.cpf = cpf;
    }
}
