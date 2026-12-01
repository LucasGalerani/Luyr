package com.luyr.Luyr.Address.dto;

import java.util.UUID;

public record AddressResponseDTO(UUID id, String street, String neighborhood, String city, String state,
                                 String streetNumber,
                                 String complement) {}
