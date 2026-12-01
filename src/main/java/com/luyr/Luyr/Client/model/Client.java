package com.luyr.Luyr.Client.model;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import com.luyr.Luyr.Address.model.Address;
import com.luyr.Luyr.Cart.model.Cart;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(unique = true, updatable = false, name = "id")
    private UUID id;

    @NotBlank
    @Column(nullable = false, name = "name")
    private String name;

    @NotBlank
    @Column(nullable = false, name = "email", unique = true)
    private String email;

    @Column(unique = true, name = "cpf")
    private String cpf;

    @Column(unique = true, name = "phone")
    private String phone;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Address> addresses;

    @NotNull
    @Column(nullable = false, name = "born_year")
    private LocalDate bornYear;

    @NotBlank
    @Column(nullable = false, name = "password")
    private String password;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Cart> carts;
}
