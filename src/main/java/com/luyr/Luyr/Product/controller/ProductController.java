package com.luyr.Luyr.Product.controller;

import java.net.URI;

import com.luyr.Luyr.Product.dto.ProductRequestDTO;
import com.luyr.Luyr.Product.dto.ProductResponseDTO;
import com.luyr.Luyr.Product.service.ProductService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllProducts(@RequestParam(value = "category", required = false) String category,
                                            @RequestParam(value = "sku", required = false) String sku) {
        var dtos = (sku == null)
                ? (category == null)
                    ? productService.getAllProducts()
                    : productService.getProductsByCategory(category)
                : productService.getProductBySku(sku);

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        ProductResponseDTO dto = productService.getProductById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/new")
    public ResponseEntity<ProductResponseDTO> createProduct(@RequestBody @Valid ProductRequestDTO productRequestDTO) {
        ProductResponseDTO dto = productService.createProduct(productRequestDTO);
        URI location = URI.create("/products/get/" + dto.id());
        return ResponseEntity
                .created(location)
                .body(dto);
    }

    @DeleteMapping("/remove/sku/{sku}")
    public ResponseEntity<Void> deleteProductBySku(@PathVariable String sku) {
        productService.removeProductBySku(sku);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> removeProductById(@PathVariable("id") Long id) {
        productService.removeProductById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Void> updateProduct(@PathVariable("id") Long id,
                                              @RequestBody @Valid ProductRequestDTO productRequestDTO) {
        productService.editProduct(productRequestDTO, id);
        return ResponseEntity.noContent().build();
    }
}
