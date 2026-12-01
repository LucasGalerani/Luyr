package com.luyr.Luyr.Order.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record OrderRequestDTO(
        @NotNull(message = "O carrinho do pedido é obrigatório.")
        UUID cart,
        @NotNull(message = "O endereço do pedido é obrigatório.")
        UUID address
) {}
