package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import lombok.Getter;

@Getter
public class ProductSkuNotFoundException extends ApiNotFoundException {
    private final String productSku;

    public ProductSkuNotFoundException(String productSku) {
        super("Produto com SKU " + productSku + " não foi encontrado.");
        this.productSku = productSku;
    }
}
