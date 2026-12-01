package com.luyr.Luyr.common.exceptions.badrequest;

import com.luyr.Luyr.common.exceptions.ApiBadRequestException;

public class EmptyCartException extends ApiBadRequestException {
    public EmptyCartException() {
        super("O pedido não pode ser criado com um carrinho vazio.");
    }
}
