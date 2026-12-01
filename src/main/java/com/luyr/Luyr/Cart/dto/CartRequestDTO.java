package com.luyr.Luyr.Cart.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.CartItem.dto.CartItemRequestDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CartRequestDTO(
        @Valid
        List<CartItemRequestDTO> cartItems,
        @NotNull(message = "O carrinho deve estar associado a um cliente.")
        UUID clientId
) {
    public CartRequestDTO {
        if (cartItems == null) {
            cartItems = new ArrayList<>();
        }
    }
}
