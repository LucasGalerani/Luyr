package com.luyr.Luyr.Product.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponseDTO(Long id, String name, BigDecimal price, String size, String category, String sku,
                                 int stock, String description, List<String> images) {}
