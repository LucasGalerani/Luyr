package com.luyr.Luyr.Product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record ProductRequestDTO(
        @NotBlank(message = "O nome do produto é obrigatório.")
        String name,
        @Positive(message = "O preço do produto precisa ser positivo.")
        BigDecimal price,
        String size,
        String category,
        String sku,
        Integer stock,
        String description,
        List<String> images
) {
    public ProductRequestDTO {
        if (price == null) price = BigDecimal.ZERO;
        if (stock == null) stock = 0;
        if (size == null) size = "";
        if (category == null) category = "";
        if (sku == null || sku.isBlank()) sku = null;
        else sku = sku.strip().toUpperCase();
    }

    public static String normalizeSku(String sku) {
        if (sku == null || sku.isBlank()) {
            return null;
        }
        return sku.strip().toUpperCase();
    }
}
