package com.luyr.Luyr.common.exceptions.conflict;

import com.luyr.Luyr.common.exceptions.ApiConflictException;
import lombok.Getter;

@Getter
public class ProductSkuAlreadyExistsException extends ApiConflictException {
    private final String sku;

    public ProductSkuAlreadyExistsException(String sku) {
        super("SKU já cadastrado: " + sku);
        this.sku = sku;
    }
}
