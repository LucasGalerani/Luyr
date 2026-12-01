package com.luyr.Luyr.common.exceptions.badrequest;

import com.luyr.Luyr.common.exceptions.ApiBadRequestException;

public class InvalidProductCategoryException extends ApiBadRequestException {
    private final String category;

    public InvalidProductCategoryException(String category) {
        super("Categoria inválida: " + category);
        this.category = category;
    }
}
