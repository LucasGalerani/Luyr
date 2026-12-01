package com.luyr.Luyr.Product.service;

import java.util.List;
import java.util.stream.Collectors;

import com.luyr.Luyr.Product.dto.ProductRequestDTO;
import com.luyr.Luyr.Product.dto.ProductResponseDTO;
import com.luyr.Luyr.Product.mapper.ProductRequestMapper;
import com.luyr.Luyr.Product.mapper.ProductResponseMapper;
import com.luyr.Luyr.Product.model.Product;
import com.luyr.Luyr.Product.repository.ProductRepository;
import com.luyr.Luyr.common.enums.ProductCategory;
import com.luyr.Luyr.common.enums.ProductSize;
import com.luyr.Luyr.common.exceptions.badrequest.InvalidProductCategoryException;
import com.luyr.Luyr.common.exceptions.badrequest.InvalidProductSizeException;
import com.luyr.Luyr.common.exceptions.conflict.ProductSkuAlreadyExistsException;
import com.luyr.Luyr.common.exceptions.notfound.ProductNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.ProductSkuNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductResponseMapper productResponseMapper;
    private final ProductRequestMapper productRequestMapper;

    @Autowired
    public ProductService(ProductRepository productRepository, ProductResponseMapper productResponseMapper,
                          ProductRequestMapper productRequestMapper) {
        this.productRepository = productRepository;
        this.productResponseMapper = productResponseMapper;
        this.productRequestMapper = productRequestMapper;
    }

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO getProductById(Long id) {
        return productRepository.findById(id)
                .map(productResponseMapper::toDTO)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public ProductResponseDTO getProductBySku(String sku) {
        String normalizedSku = ProductRequestDTO.normalizeSku(sku);

        if (normalizedSku == null) {
            throw new ProductSkuNotFoundException(sku);
        }

        return productRepository.findBySku(normalizedSku)
                .map(productResponseMapper::toDTO)
                .orElseThrow(() -> new ProductSkuNotFoundException(sku));
    }

    public List<ProductResponseDTO> getProductsByCategory(String category) {
        ProductCategory productCategory = ProductCategory.from(category);

        if (productCategory == null) {
            throw new InvalidProductCategoryException(category);
        }

        return productRepository.findAllByCategory(productCategory).stream()
                .map(productResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        String category = productRequestDTO.category().strip();
        String size = productRequestDTO.size().strip();
        String sku = productRequestDTO.sku();

        if (ProductCategory.from(category) == null) {
            throw new InvalidProductCategoryException(category);
        }

        if (ProductSize.from(size) == null) {
            throw new InvalidProductSizeException(size);
        }

        if (sku != null && productRepository.findBySku(sku).isPresent()) {
            throw new ProductSkuAlreadyExistsException(sku);
        }

        return productResponseMapper.toDTO(
                productRepository.save(productRequestMapper.toProduct(productRequestDTO))
        );
    }

    public void editProduct(ProductRequestDTO productRequestDTO, Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        String category = productRequestDTO.category().strip();
        String size = productRequestDTO.size().strip();
        String sku = productRequestDTO.sku();

        ProductCategory productCategory = ProductCategory.from(category);
        if (productCategory == null) {
            throw new InvalidProductCategoryException(category);
        }

        ProductSize productSize = ProductSize.from(size);
        if (productSize == null) {
            throw new InvalidProductSizeException(size);
        }

        if (sku != null && !sku.equals(product.getSku()) && productRepository.findBySku(sku).isPresent()) {
            throw new ProductSkuAlreadyExistsException(sku);
        }

        product.setName(productRequestDTO.name());
        product.setPrice(productRequestDTO.price());
        product.setSize(productSize);
        product.setCategory(productCategory);
        if (sku != null) {
            product.setSku(sku);
        }
        product.setStock(productRequestDTO.stock());

        if (productRequestDTO.description() != null) {
            product.setDescription(productRequestDTO.description());
        }
        if (productRequestDTO.images() != null) {
            product.setImages(productRequestDTO.images());
        }

        productRepository.save(product);
    }

    public void removeProductById(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }

    public void removeProductBySku(String sku) {
        String normalizedSku = ProductRequestDTO.normalizeSku(sku);

        if (normalizedSku == null || productRepository.findBySku(normalizedSku).isEmpty()) {
            throw new ProductSkuNotFoundException(sku);
        }
        productRepository.deleteBySku(normalizedSku);
    }
}
