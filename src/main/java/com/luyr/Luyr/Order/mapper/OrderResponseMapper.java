package com.luyr.Luyr.Order.mapper;

import com.luyr.Luyr.Cart.mapper.CartResponseMapper;
import com.luyr.Luyr.Order.dto.OrderResponseDTO;
import com.luyr.Luyr.Order.model.Order;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderResponseMapper {
    private final CartResponseMapper cartResponseMapper;

    @Autowired
    public OrderResponseMapper(CartResponseMapper cartResponseMapper) {
        this.cartResponseMapper = cartResponseMapper;
    }

    public OrderResponseDTO toDTO(Order order) {
        return new OrderResponseDTO(
            order.getId(),
            order.getOrderDate(),
            order.getAddress(),
            order.getTotalValue(),
            order.getCart() != null ? cartResponseMapper.toDTO(order.getCart()) : null,
            order.getStatus() != null ? order.getStatus().name() : null
        );
    }
}
