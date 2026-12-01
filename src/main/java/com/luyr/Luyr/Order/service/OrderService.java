package com.luyr.Luyr.Order.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import com.luyr.Luyr.Address.repository.AddressRepository;
import com.luyr.Luyr.Cart.repository.CartRepository;
import com.luyr.Luyr.Client.repository.ClientRepository;
import com.luyr.Luyr.Order.dto.OrderRequestDTO;
import com.luyr.Luyr.Order.dto.OrderResponseDTO;
import com.luyr.Luyr.Order.mapper.OrderResponseMapper;
import com.luyr.Luyr.Order.model.Order;
import com.luyr.Luyr.Order.repository.OrderRepository;
import com.luyr.Luyr.Product.mapper.ProductResponseMapper;
import com.luyr.Luyr.Product.model.Product;
import com.luyr.Luyr.Product.repository.ProductRepository;

import com.luyr.Luyr.common.enums.OrderStatus;
import com.luyr.Luyr.common.exceptions.badrequest.EmptyCartException;
import com.luyr.Luyr.common.exceptions.notfound.AddressNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.CartNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.ClientNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.OrderNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final OrderResponseMapper orderResponseMapper;
    private final AddressRepository addressRepository;
    private final ClientRepository clientRepository;
    private final ProductResponseMapper productResponseMapper;

    @Autowired
    public OrderService(OrderRepository orderRepository, ProductRepository productRepository,
                        CartRepository cartRepository, OrderResponseMapper orderResponseMapper,
                        AddressRepository addressRepository, ClientRepository clientRepository,
                        ProductResponseMapper productResponseMapper) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
        this.orderResponseMapper = orderResponseMapper;
        this.addressRepository = addressRepository;
        this.clientRepository = clientRepository;
        this.productResponseMapper = productResponseMapper;
    }

    @Transactional
    public OrderResponseDTO createOrder(OrderRequestDTO orderRequestDTO) {
        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setAddress(
            addressRepository.findById(orderRequestDTO.address())
                .orElseThrow(() -> new AddressNotFoundException(orderRequestDTO.address()))
        );
        order.setCart(
            cartRepository.findById(orderRequestDTO.cart())
                .orElseThrow(() -> new CartNotFoundException(orderRequestDTO.cart()))
        );
        List<Long> productIds = order.getCart().getCartItems().stream()
            .map(item -> item.getId().getProductId())
            .collect(Collectors.toList());

        Map<Long, Product> productMap = productRepository.findAllById(productIds).stream()
            .collect(Collectors.toMap(Product::getId, product -> product));

        BigDecimal totalValue = order.getCart().getCartItems().stream()
            .map(item -> {
                Product product = productMap.get(item.getId().getProductId());
                if (product != null) {
                    return product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
                } else {
                    return BigDecimal.ZERO;
                }
            })
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalValue(totalValue);

        if (totalValue.signum() <= 0) {
            throw new EmptyCartException();
        }

        order.setStatus(OrderStatus.PENDENTE);

        return orderResponseMapper.toDTO(orderRepository.save(order));
    }

    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(orderResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public OrderResponseDTO getOrderById(UUID id) {
        return orderRepository.findById(id)
                .map(orderResponseMapper::toDTO)
                .orElseThrow(
                    () -> new OrderNotFoundException(id)
                );
    }

    public List<OrderResponseDTO> getOrdersByClientId(UUID id) {
        if (!clientRepository.existsById(id)) {
            throw new ClientNotFoundException(id);
        }
        return orderRepository.findByCart_Client_Id(id).stream()
                .map(orderResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void removeOrderById(UUID id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException(id);
        }
        orderRepository.deleteById(id);
    }
}
