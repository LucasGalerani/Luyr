package com.luyr.Luyr.Address.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.luyr.Luyr.Client.model.Client;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_addresses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, unique = true, name = "id")
    private UUID id;

    @NotBlank
    @Column(nullable = false, name = "street")
    private String street;

    @NotBlank
    @Column(nullable = false, name = "neighborhood")
    private String neighborhood;

    @NotBlank
    @Column(nullable = false, name = "city")
    private String city;

    @NotBlank
    @Column(nullable = false, name = "state")
    private String state;

    @NotBlank
    @Column(name = "street_number", nullable = false)
    private String streetNumber;

    @Column(name = "complement")
    private String complement;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(nullable = false, name = "client_id")
    private Client client;
}
