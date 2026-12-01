package com.luyr.Luyr.Client.dto;

import java.time.LocalDate;
import java.util.UUID;

public record ClientResponseDTO(UUID id, String cpf, String name, String email, String phone,
                                LocalDate bornYear) {}
