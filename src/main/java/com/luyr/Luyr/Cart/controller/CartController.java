package com.luyr.Luyr.Cart.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.Cart.dto.CartRequestDTO;
import com.luyr.Luyr.Cart.dto.CartResponseDTO;
import com.luyr.Luyr.Cart.service.CartService;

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
@RequestMapping("/carts")
public class CartController {
    private final CartService cartService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<CartResponseDTO>> getCarts(@RequestParam(value = "client", defaultValue = "all") String clientId) {
        List<CartResponseDTO> dto = (clientId.equals("all"))
                ? cartService.getAllCarts()
                : cartService.getCartsByClient(UUID.fromString(clientId));

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<CartResponseDTO> getCartById(@PathVariable UUID id) {
        CartResponseDTO dto = cartService.getCartById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/new")
    public ResponseEntity<CartResponseDTO> createCart(@RequestBody @Valid CartRequestDTO cartRequestDTO) {
        CartResponseDTO dto = cartService.createCart(cartRequestDTO);
        URI location = URI.create("/carts/get/" + dto.id());
        return ResponseEntity
                .created(location)
                .body(dto);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<CartResponseDTO> removeCart(@PathVariable UUID id) {
        cartService.removeCartById(id);
        return ResponseEntity.noContent().build();
    }
}
