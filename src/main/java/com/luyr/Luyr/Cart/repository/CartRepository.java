package com.luyr.Luyr.Cart.repository;

import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.Cart.model.Cart;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, UUID> {
    List<Cart> findByClientId(UUID clientId);
    List<Cart> findByClientIdAndIsCheckedOut(UUID clientId, boolean isCheckedOut);
}
