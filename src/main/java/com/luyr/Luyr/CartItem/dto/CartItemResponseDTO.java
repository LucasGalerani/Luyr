package com.luyr.Luyr.CartItem.dto;

import java.time.LocalDateTime;

import com.luyr.Luyr.CartItem.model.CartItemId;
import com.luyr.Luyr.Product.model.Product;

public record CartItemResponseDTO(CartItemId id, Product product, int quantity, LocalDateTime createdDate) {}
