package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import lombok.Getter;
import java.util.UUID;

@Getter
public class OrderNotFoundException extends ApiNotFoundException {
    private final UUID orderId;

    public OrderNotFoundException(UUID orderId) {
        super("Pedido com ID " + orderId + " não foi encontrado.");
        this.orderId = orderId;
    }
}
