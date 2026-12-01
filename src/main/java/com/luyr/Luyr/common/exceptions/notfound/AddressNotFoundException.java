package com.luyr.Luyr.common.exceptions.notfound;

import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import lombok.Getter;
import java.util.UUID;

@Getter
public class AddressNotFoundException extends ApiNotFoundException {
    private final UUID addressId;

    public AddressNotFoundException(UUID addressId) {
        super("Endereço com ID " + addressId + " não foi encontrado.");
        this.addressId = addressId;
    }
}
