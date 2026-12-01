package com.luyr.Luyr.common.exceptions.badrequest;

import com.luyr.Luyr.common.exceptions.ApiBadRequestException;

public class InvalidOrderStatusException extends ApiBadRequestException {
    private final String status;

    public InvalidOrderStatusException(String status) {
        super("Status de pedido inválido: " + status);
        this.status = status;
    }
}
