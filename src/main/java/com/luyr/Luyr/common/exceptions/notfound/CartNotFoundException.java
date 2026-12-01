package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import lombok.Getter;
import java.util.UUID;

@Getter
public class CartNotFoundException extends ApiNotFoundException {
    private final UUID cartId;

    public CartNotFoundException(UUID cartId) {
        super("Carrinho com ID " + cartId + " não foi encontrado.");
        this.cartId = cartId;
    }
}
