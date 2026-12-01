package com.luyr.Luyr.CartItem.controller;

import java.net.URI;
import java.util.UUID;

import com.luyr.Luyr.CartItem.dto.CartItemRequestDTO;
import com.luyr.Luyr.CartItem.dto.CartItemResponseDTO;
import com.luyr.Luyr.CartItem.service.CartItemService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart-items")
public class CartItemController {
    private final CartItemService cartItemService;

    @Autowired
    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @GetMapping("/get")
    public ResponseEntity<?> getCartItems(@RequestParam(value = "carts", defaultValue = "all") String cartId,
                                          @RequestParam(value = "products", defaultValue = "all") String productId) {
        if (!cartId.equals("all")) {
            var dto = (productId.equals("all"))
                    ? cartItemService.getCartItemsByCart(UUID.fromString(cartId))
                    : cartItemService.getCartItemById(Long.parseLong(productId), UUID.fromString(cartId));
            return ResponseEntity.ok(dto);
        }

        var dto = (productId.equals("all"))
                ? cartItemService.getAllCartItems()
                : cartItemService.getCartItemsByProduct(Long.parseLong(productId));
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/new")
    public ResponseEntity<CartItemResponseDTO> createCartItem(@RequestBody @Valid CartItemRequestDTO cartItemRequestDTO) {
        CartItemResponseDTO dto = cartItemService.createCartItem(cartItemRequestDTO);
        URI location = URI.create("/cart-items/get?carts=" + dto.id().getCartId()
                + "&products=" + dto.id().getProductId());
        return ResponseEntity
                .created(location)
                .body(dto);
    }

    @DeleteMapping("/remove/{cartId}/{productId}")
    public ResponseEntity<Void> removeCartItem(@PathVariable("cartId") UUID cartId,
                                               @PathVariable("productId") Long productId) {
        cartItemService.removeCartItem(cartId, productId);
        return ResponseEntity.noContent().build();
    }
}
