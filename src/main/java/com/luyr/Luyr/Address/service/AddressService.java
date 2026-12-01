package com.luyr.Luyr.Address.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.luyr.Luyr.Address.dto.AddressRequestDTO;
import com.luyr.Luyr.Address.dto.AddressResponseDTO;
import com.luyr.Luyr.Address.mapper.AddressRequestMapper;
import com.luyr.Luyr.Address.mapper.AddressResponseMapper;
import com.luyr.Luyr.Address.model.Address;
import com.luyr.Luyr.Address.repository.AddressRepository;
import com.luyr.Luyr.Client.repository.ClientRepository;

import com.luyr.Luyr.common.exceptions.notfound.AddressNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.ClientNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {
    private final AddressRepository addressRepository;
    private final ClientRepository clientRepository;
    private final AddressRequestMapper addressRequestMapper;
    private final AddressResponseMapper addressResponseMapper;

    @Autowired
    public AddressService(AddressRepository addressRepository, ClientRepository clientRepository,
                          AddressRequestMapper addressRequestMapper, AddressResponseMapper addressResponseMapper) {
        this.addressRepository = addressRepository;
        this.clientRepository = clientRepository;
        this.addressRequestMapper = addressRequestMapper;
        this.addressResponseMapper = addressResponseMapper;
    }

    public List<AddressResponseDTO> getAllAddresses() {
        return addressRepository.findAll().stream()
                .map(addressResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public AddressResponseDTO getAddressById(UUID id) {
        return addressRepository.findById(id)
                .map(addressResponseMapper::toDTO)
                .orElseThrow(() -> new AddressNotFoundException(id));
    }

    public List<AddressResponseDTO> getAddressesByClient(UUID id) {
        return addressRepository.findByClientId(id).stream()
                .map(addressResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public AddressResponseDTO createAddress(AddressRequestDTO addressRequestDTO, UUID id) {
        Address address = addressRequestMapper.toAddress(addressRequestDTO);
        address.setClient(clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id)));
        return addressResponseMapper.toDTO(addressRepository.save(address));
    }
}
