package com.luyr.Luyr.Address.mapper;

import com.luyr.Luyr.Address.dto.AddressRequestDTO;
import com.luyr.Luyr.Address.model.Address;

import org.springframework.stereotype.Component;

@Component
public class AddressRequestMapper {
    public Address toAddress(AddressRequestDTO addressRequestDTO) {
        return new Address(
            null,
            addressRequestDTO.street(),
            addressRequestDTO.neighborhood(),
            addressRequestDTO.city(),
            addressRequestDTO.state(),
            addressRequestDTO.streetNumber(),
            addressRequestDTO.complement(),
            null
        );
    }
}
