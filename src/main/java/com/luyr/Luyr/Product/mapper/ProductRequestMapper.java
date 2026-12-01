package com.luyr.Luyr.Product.mapper;

import com.luyr.Luyr.Product.dto.ProductRequestDTO;
import com.luyr.Luyr.Product.model.Product;

import com.luyr.Luyr.common.enums.ProductCategory;
import com.luyr.Luyr.common.enums.ProductSize;
import org.springframework.stereotype.Component;

@Component
public class ProductRequestMapper {
    public Product toProduct(ProductRequestDTO productRequestDTO) {
        return new Product(
            null,
            productRequestDTO.name(),
            productRequestDTO.price(),
            ProductSize.from(productRequestDTO.size()),
            ProductCategory.from(productRequestDTO.category()),
            productRequestDTO.sku(),
            productRequestDTO.stock(),
            productRequestDTO.description(),
            productRequestDTO.images()
        );
    }
}
