package com.luyr.Luyr.CartItem.mapper;

import com.luyr.Luyr.CartItem.dto.CartItemRequestDTO;
import com.luyr.Luyr.CartItem.model.CartItem;
import com.luyr.Luyr.CartItem.model.CartItemId;

import org.springframework.stereotype.Component;

@Component
public class CartItemRequestMapper {
    public CartItem toCartItem(CartItemRequestDTO cartItemRequestDTO) {
        return new CartItem(
            new CartItemId(
                cartItemRequestDTO.id().getCartId(),
                cartItemRequestDTO.id().getProductId()
            ),
            null,
            cartItemRequestDTO.quantity(),
            null,
            null
        );
    }
}
