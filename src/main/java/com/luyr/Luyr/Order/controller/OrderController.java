package com.luyr.Luyr.Order.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.Order.dto.OrderRequestDTO;
import com.luyr.Luyr.Order.dto.OrderResponseDTO;
import com.luyr.Luyr.Order.service.OrderService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @GetMapping("/get")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        List<OrderResponseDTO> dtos = orderService.getAllOrders();
        return ResponseEntity.ok().body(dtos);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable("id") UUID id) {
        OrderResponseDTO dto = orderService.getOrderById(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping("/get/client/{id}")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByClient(@PathVariable("id") UUID id) {
        List<OrderResponseDTO> dtos = orderService.getOrdersByClientId(id);
        return ResponseEntity.ok().body(dtos);
    }

    @PostMapping("/new")
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody @Valid OrderRequestDTO orderRequestDTO) {
        OrderResponseDTO dto = orderService.createOrder(orderRequestDTO);
        URI location = URI.create("/orders/get/" + dto.id());
        return ResponseEntity
                .created(location)
                .body(dto);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> removeOrder(@PathVariable UUID id) {
        orderService.removeOrderById(id);
        return ResponseEntity.noContent().build();
    }
}
