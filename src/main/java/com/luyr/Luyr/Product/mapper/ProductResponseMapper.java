package com.luyr.Luyr.Product.mapper;

import com.luyr.Luyr.Product.dto.ProductResponseDTO;
import com.luyr.Luyr.Product.model.Product;

import org.springframework.stereotype.Component;

@Component
public class ProductResponseMapper {
    public ProductResponseDTO toDTO(Product product) {
        return new ProductResponseDTO(
            product.getId(),
            product.getName(),
            product.getPrice(),
            product.getSize() != null ? product.getSize().name() : null,
            product.getCategory() != null ? product.getCategory().getLabel() : null,
            product.getSku(),
            product.getStock(),
            product.getDescription(),
            product.getImages()
        );
    }
}
