package com.luyr.Luyr.CartItem.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import com.luyr.Luyr.Cart.model.Cart;
import com.luyr.Luyr.Product.model.Product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_cart_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    @EmbeddedId
    private CartItemId id;

    @ManyToOne
    @MapsId("productId")
    @JoinColumn(nullable = false, name = "product_id")
    private Product product;

    @Min(1)
    @Column(nullable = false, name = "quantity")
    private int quantity;

    @NotNull
    @Column(nullable = false, name = "created_date")
    private LocalDateTime createdDate;

    @ManyToOne
    @MapsId("cartId")
    @JoinColumn(nullable = false, name = "cart_id")
    private Cart cart;
}
