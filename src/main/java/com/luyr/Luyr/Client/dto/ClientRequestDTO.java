package com.luyr.Luyr.Client.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ClientRequestDTO(
        @NotBlank(message = "O nome é obrigatório.")
        String name,
        @NotBlank(message = "O email é obrigatório.")
        String email,
        @NotBlank(message = "O CPF é obrigatório")
        String cpf,
        String phone,
        @NotNull(message = "A data de nascimento é obrigatória.")
        LocalDate bornYear,
        @NotBlank(message = "A senha é obrigatória.")
        String password) {
    public ClientRequestDTO {
        if (name != null) name = name.strip();
        if (email != null) email = email.strip();
        if (cpf != null) cpf = cpf.strip();
        phone = (phone == null || phone.isBlank()) ? null : phone.strip();
    }
}
