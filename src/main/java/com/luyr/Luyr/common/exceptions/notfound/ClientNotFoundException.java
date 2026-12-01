package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import lombok.Getter;
import java.util.UUID;

@Getter
public class ClientNotFoundException extends ApiNotFoundException {
    private final UUID clientId;

    public ClientNotFoundException(UUID clientId) {
        super("Cliente com ID " + clientId + " não foi encontrado.");
        this.clientId = clientId;
    }
}
