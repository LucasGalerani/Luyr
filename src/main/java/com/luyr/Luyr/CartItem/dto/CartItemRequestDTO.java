package com.luyr.Luyr.CartItem.dto;

import com.luyr.Luyr.CartItem.model.CartItemId;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CartItemRequestDTO(
        @NotNull(message = "O produto e o carrinho são obrigatórios.")
        CartItemId id,
        @Min(value = 1, message = "A quantidade mínima de um item no carrinho deve ser 1.")
        int quantity
) {}
