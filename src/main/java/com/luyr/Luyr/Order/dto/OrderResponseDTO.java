package com.luyr.Luyr.Order.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.luyr.Luyr.Address.model.Address;
import com.luyr.Luyr.Cart.dto.CartResponseDTO;

public record OrderResponseDTO(UUID id, LocalDateTime orderDate, Address address, BigDecimal totalValue,
                               CartResponseDTO cart, String status) {}
