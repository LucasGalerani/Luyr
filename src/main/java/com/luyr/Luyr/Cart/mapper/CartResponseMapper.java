package com.luyr.Luyr.Cart.mapper;

import java.util.stream.Collectors;

import com.luyr.Luyr.Cart.dto.CartResponseDTO;
import com.luyr.Luyr.Cart.model.Cart;
import com.luyr.Luyr.CartItem.mapper.CartItemResponseMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CartResponseMapper {
    private final CartItemResponseMapper cartItemResponseMapper;

    @Autowired
    public CartResponseMapper(CartItemResponseMapper cartItemResponseMapper) {
        this.cartItemResponseMapper = cartItemResponseMapper;
    }

    public CartResponseDTO toDTO(Cart cart) {
        return new CartResponseDTO(
            cart.getId(),
            cart.getCartItems().stream()
                    .map(cartItemResponseMapper::toDTO)
                    .collect(Collectors.toList())
        );
    }
}
