package com.luyr.Luyr.Cart.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.luyr.Luyr.Cart.dto.CartRequestDTO;
import com.luyr.Luyr.Cart.dto.CartResponseDTO;
import com.luyr.Luyr.Cart.mapper.CartResponseMapper;
import com.luyr.Luyr.Cart.model.Cart;
import com.luyr.Luyr.Cart.repository.CartRepository;
import com.luyr.Luyr.CartItem.model.CartItem;
import com.luyr.Luyr.CartItem.model.CartItemId;
import com.luyr.Luyr.CartItem.repository.CartItemRepository;
import com.luyr.Luyr.Client.model.Client;
import com.luyr.Luyr.Client.repository.ClientRepository;
import com.luyr.Luyr.Product.repository.ProductRepository;

import com.luyr.Luyr.common.exceptions.notfound.CartNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.ClientNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartService {

    private final CartResponseMapper cartResponseMapper;
    private final CartRepository cartRepository;
    private final ClientRepository clientRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    @Autowired
    public CartService(CartResponseMapper cartResponseMapper, CartRepository cartRepository,
                       ClientRepository clientRepository, CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartResponseMapper = cartResponseMapper;
        this.cartRepository = cartRepository;
        this.clientRepository = clientRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public List<CartResponseDTO> getAllCarts() {
        return cartRepository.findAll().stream()
                .map(cartResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CartResponseDTO createCart(CartRequestDTO cartRequestDTO) {
        Client client = clientRepository.findById(cartRequestDTO.clientId())
                .orElseThrow(() -> new ClientNotFoundException(cartRequestDTO.clientId()));

        Cart cart = cartRepository.save(new Cart(null, LocalDateTime.now(), null, false, client));

        List<CartItem> cartItems = new ArrayList<>();
        cartRequestDTO.cartItems().forEach(item -> {
            CartItemId itemId = new CartItemId(cart.getId(), item.id().getProductId());
            cartItems.add(cartItemRepository.findById(itemId).orElseGet(() -> cartItemRepository.save(new CartItem(
                    itemId,
                    productRepository.findById(itemId.getProductId())
                            .orElseThrow(() -> new ProductNotFoundException(itemId.getProductId())),
                    item.quantity(),
                    LocalDateTime.now(),
                    cart))));
        });

        cart.setCartItems(cartItems);
        return cartResponseMapper.toDTO(cartRepository.save(cart));
    }

    public CartResponseDTO getCartById(UUID id) {
        return cartRepository.findById(id)
                .map(cartResponseMapper::toDTO)
                .orElseThrow(() -> new CartNotFoundException(id));
    }

    public List<CartResponseDTO> getCartsByClient(UUID id) {
        return cartRepository.findByClientId(id).stream()
                .map(cartResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void removeCartById(UUID id) {
        if (!cartRepository.existsById(id)) {
            throw new CartNotFoundException(id);
        }
        cartRepository.deleteById(id);
    }

    public List<CartResponseDTO> getCartsByChecked(UUID clientId, boolean isCheckedOut) {
        return cartRepository.findByClientIdAndIsCheckedOut(clientId, isCheckedOut).stream()
                .map(cartResponseMapper::toDTO)
                .collect(Collectors.toList());
    }
}
