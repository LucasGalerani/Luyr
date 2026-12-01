package com.luyr.Luyr.Order.repository;

import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.Order.model.Order;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByCart_Client_Id(UUID clientId);
}
