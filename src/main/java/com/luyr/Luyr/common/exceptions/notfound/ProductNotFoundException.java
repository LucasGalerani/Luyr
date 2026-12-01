package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import lombok.Getter;

@Getter
public class ProductNotFoundException extends ApiNotFoundException {
    private final Long productId;

    public ProductNotFoundException(Long productId) {
        super("Produto com ID " + productId + " não foi encontrado.");
        this.productId = productId;
    }
}
