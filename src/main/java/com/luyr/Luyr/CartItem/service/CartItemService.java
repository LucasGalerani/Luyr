package com.luyr.Luyr.CartItem.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.luyr.Luyr.Cart.model.Cart;
import com.luyr.Luyr.Cart.repository.CartRepository;
import com.luyr.Luyr.CartItem.dto.CartItemRequestDTO;
import com.luyr.Luyr.CartItem.dto.CartItemResponseDTO;
import com.luyr.Luyr.CartItem.mapper.CartItemResponseMapper;
import com.luyr.Luyr.CartItem.model.CartItem;
import com.luyr.Luyr.CartItem.model.CartItemId;
import com.luyr.Luyr.CartItem.repository.CartItemRepository;
import com.luyr.Luyr.Product.model.Product;
import com.luyr.Luyr.Product.repository.ProductRepository;

import com.luyr.Luyr.common.exceptions.notfound.CartItemNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.CartNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartItemService {
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final CartItemResponseMapper cartItemResponseMapper;

    @Autowired
    public CartItemService(ProductRepository productRepository, CartItemRepository cartItemRepository,
                           CartRepository cartRepository, CartItemResponseMapper cartItemResponseMapper) {
        this.productRepository = productRepository;
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
        this.cartItemResponseMapper = cartItemResponseMapper;
    }

    public List<CartItemResponseDTO> getAllCartItems() {
        return cartItemRepository.findAll().stream()
                .map(cartItemResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CartItemResponseDTO getCartItemById(Long productId, UUID cartId) {
        return cartItemRepository.findById(new CartItemId(cartId, productId))
                .map(cartItemResponseMapper::toDTO)
                .orElseThrow(CartItemNotFoundException::new);
    }

    public List<CartItemResponseDTO> getCartItemsByCart(UUID id) {
        return cartItemRepository.findByIdCartId(id).stream()
                .map(cartItemResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<CartItemResponseDTO> getCartItemsByProduct(Long id) {
        return cartItemRepository.findByIdProductId(id).stream()
                .map(cartItemResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CartItemResponseDTO createCartItem(CartItemRequestDTO cartItemRequestDTO) {
        Product product = productRepository.findById(cartItemRequestDTO.id().getProductId())
            .orElseThrow(
                () -> new ProductNotFoundException(cartItemRequestDTO.id().getProductId())
            );

        Cart cart = cartRepository.findById(cartItemRequestDTO.id().getCartId())
            .orElseThrow(
                () -> new CartNotFoundException(cartItemRequestDTO.id().getCartId())
            );

        CartItem cartItem = new CartItem(
            cartItemRequestDTO.id(),
            product,
            cartItemRequestDTO.quantity(),
            LocalDateTime.now(),
            cart
        );

        return cartItemResponseMapper.toDTO(cartItemRepository.save(cartItem));
    }

    public void removeCartItem(UUID cartId, Long productId) {
        CartItemId id = new CartItemId(cartId, productId);
        if (!cartItemRepository.existsById(id)) {
            throw new CartItemNotFoundException();
        }
        cartItemRepository.deleteById(id);
    }
}
