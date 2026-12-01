package com.luyr.Luyr.CartItem.mapper;

import com.luyr.Luyr.CartItem.dto.CartItemResponseDTO;
import com.luyr.Luyr.CartItem.model.CartItem;

import org.springframework.stereotype.Component;

@Component
public class CartItemResponseMapper {
    public CartItemResponseDTO toDTO(CartItem cartItem) {
        return new CartItemResponseDTO(
            cartItem.getId(),
            cartItem.getProduct(),
            cartItem.getQuantity(),
            cartItem.getCreatedDate()
        );
    }
}
