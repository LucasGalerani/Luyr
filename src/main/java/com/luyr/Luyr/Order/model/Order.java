package com.luyr.Luyr.Order.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.luyr.Luyr.common.enums.OrderStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import com.luyr.Luyr.Address.model.Address;
import com.luyr.Luyr.Cart.model.Cart;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(unique = true, updatable = false, name = "id")
    private UUID id;

    @NotNull
    @Column(nullable = false, name = "order_date")
    private LocalDateTime orderDate;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;

    @NotNull
    @Positive
    @Column(nullable = false, precision = 19, scale = 2, name = "total_value")
    private BigDecimal totalValue;

    @OneToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    @Column(nullable = false, name = "status")
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
