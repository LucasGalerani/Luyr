package com.luyr.Luyr.CartItem.repository;

import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.CartItem.model.CartItem;
import com.luyr.Luyr.CartItem.model.CartItemId;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, CartItemId> {
    public List<CartItem> findByIdCartId(UUID id);
    public List<CartItem> findByIdProductId(Long id);
}
