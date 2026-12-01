package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;

public class CartItemNotFoundException extends ApiNotFoundException {
    public CartItemNotFoundException() {
        super("Item não encontrado.");
    }
}
