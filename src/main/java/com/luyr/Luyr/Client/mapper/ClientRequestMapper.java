package com.luyr.Luyr.Client.mapper;

import com.luyr.Luyr.Client.dto.ClientRequestDTO;
import com.luyr.Luyr.Client.model.Client;

import org.springframework.stereotype.Component;

@Component
public class ClientRequestMapper {
    public Client toClient(ClientRequestDTO clientRequestDTO) {
        return new Client(
            null,
            clientRequestDTO.name(),
            clientRequestDTO.email(),
            clientRequestDTO.cpf(),
            clientRequestDTO.phone(),
            null,
            clientRequestDTO.bornYear(),
            clientRequestDTO.password(),
            null
        );
    }
}
