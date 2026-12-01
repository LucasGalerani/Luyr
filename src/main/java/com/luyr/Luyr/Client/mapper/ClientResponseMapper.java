package com.luyr.Luyr.Client.mapper;

import com.luyr.Luyr.Client.dto.ClientResponseDTO;
import com.luyr.Luyr.Client.model.Client;

import org.springframework.stereotype.Component;

@Component
public class ClientResponseMapper {
    public ClientResponseDTO toDTO(Client client) {
        return new ClientResponseDTO(
            client.getId(),
            client.getCpf(),
            client.getName(),
            client.getEmail(),
            client.getPhone(),
            client.getBornYear()
        );
    }
}
