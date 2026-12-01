package com.luyr.Luyr.Address.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.Address.dto.AddressRequestDTO;
import com.luyr.Luyr.Address.dto.AddressResponseDTO;
import com.luyr.Luyr.Address.service.AddressService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/addresses")
public class AddressController {
    private final AddressService addressService;

    @Autowired
    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<AddressResponseDTO>> getAddresses(@RequestParam(value = "clients",
            defaultValue = "all") String clientId) {
        List<AddressResponseDTO> dto = (clientId.equals("all"))
                ? addressService.getAllAddresses()
                : addressService.getAddressesByClient(UUID.fromString(clientId));
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<AddressResponseDTO> getAddressById(@PathVariable UUID id) {
        AddressResponseDTO dto = addressService.getAddressById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/new/{id}")
    public ResponseEntity<AddressResponseDTO> createAddress(@RequestBody @Valid AddressRequestDTO address,
                                                            @PathVariable UUID id) {
        AddressResponseDTO dto = addressService.createAddress(address, id);
        URI location = URI.create("/addresses/get/" + dto.id());
        return ResponseEntity
                .created(location)
                .body(dto);
    }
}
