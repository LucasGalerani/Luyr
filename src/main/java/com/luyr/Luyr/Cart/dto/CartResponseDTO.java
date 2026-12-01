package com.luyr.Luyr.Cart.dto;

import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.CartItem.dto.CartItemResponseDTO;

public record CartResponseDTO(UUID id, List<CartItemResponseDTO> cartItems) {}
