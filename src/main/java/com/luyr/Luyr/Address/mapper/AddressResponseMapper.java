package com.luyr.Luyr.Address.mapper;

import com.luyr.Luyr.Address.dto.AddressResponseDTO;
import com.luyr.Luyr.Address.model.Address;

import org.springframework.stereotype.Component;

@Component
public class AddressResponseMapper {
    public AddressResponseDTO toDTO(Address address) {
        return new AddressResponseDTO(
            address.getId(),
            address.getStreet(),
            address.getNeighborhood(),
            address.getCity(),
            address.getState(),
            address.getStreetNumber(),
            address.getComplement()
        );
    }
}
