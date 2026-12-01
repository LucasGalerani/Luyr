package com.luyr.Luyr.Product.repository;

import java.util.List;
import java.util.Optional;

import com.luyr.Luyr.Product.model.Product;

import com.luyr.Luyr.common.enums.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findAllByCategory(ProductCategory category);

    Optional<Product> findBySku(String sku);

    @Transactional
    void deleteBySku(String sku);
}
