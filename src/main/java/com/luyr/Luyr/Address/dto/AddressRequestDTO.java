package com.luyr.Luyr.Address.dto;

import jakarta.validation.constraints.NotBlank;

public record AddressRequestDTO(
        @NotBlank(message = "A rua é obrigatória.")
        String street,
        @NotBlank(message = "O bairro é obrigatório.")
        String neighborhood,
        @NotBlank(message = "A cidade é obrigatória.")
        String city,
        @NotBlank(message = "O estado é obrigatório.")
        String state,
        @NotBlank(message = "O número do endereço é obrigatório.")
        String streetNumber,
        String complement
) {}
