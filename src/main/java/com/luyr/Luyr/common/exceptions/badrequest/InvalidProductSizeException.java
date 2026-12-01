package com.luyr.Luyr.common.exceptions.badrequest;

import com.luyr.Luyr.common.exceptions.ApiBadRequestException;

public class InvalidProductSizeException extends ApiBadRequestException {
    private final String size;

    public InvalidProductSizeException(String size) {
        super("Tamanho inválido: " + size);
        this.size = size;
    }
}
