package com.luyr.Luyr.Client.service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import com.luyr.Luyr.Cart.dto.CartRequestDTO;
import com.luyr.Luyr.Cart.service.CartService;
import com.luyr.Luyr.Client.dto.ClientRequestDTO;
import com.luyr.Luyr.Client.dto.ClientResponseDTO;
import com.luyr.Luyr.Client.mapper.ClientRequestMapper;
import com.luyr.Luyr.Client.mapper.ClientResponseMapper;
import com.luyr.Luyr.Client.model.Client;
import com.luyr.Luyr.Client.repository.ClientRepository;
import com.luyr.Luyr.common.exceptions.badrequest.InvalidClientCpfException;
import com.luyr.Luyr.common.exceptions.conflict.ClientCpfAlreadyExistsException;
import com.luyr.Luyr.common.exceptions.conflict.ClientEmailAlreadyExistsException;
import com.luyr.Luyr.common.exceptions.conflict.ClientPhoneAlreadyExistsException;
import com.luyr.Luyr.common.exceptions.notfound.ClientCpfNotFoundException;
import com.luyr.Luyr.common.exceptions.notfound.ClientNotFoundException;
import com.luyr.Luyr.common.util.CPFUtil;
import com.luyr.Luyr.common.util.HashUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {
    private final ClientRepository clientRepository;
    private final ClientResponseMapper clientResponseMapper;
    private final ClientRequestMapper clientRequestMapper;
    private final CartService cartService;

    @Autowired
    public ClientService(ClientRepository clientRepository, ClientResponseMapper clientResponseMapper,
                         ClientRequestMapper clientRequestMapper, CartService cartService) {
        this.clientRepository = clientRepository;
        this.clientResponseMapper = clientResponseMapper;
        this.clientRequestMapper = clientRequestMapper;
        this.cartService = cartService;
    }

    public List<ClientResponseDTO> getAllClients() {
        return clientRepository.findAll().stream()
                .map(clientResponseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ClientResponseDTO getClientById(UUID id) {
        return clientRepository.findById(id)
                .map(clientResponseMapper::toDTO)
                .orElseThrow(
                    () -> new ClientNotFoundException(id)
                );
    }

    public ClientResponseDTO getClientByCpf(String cpf) {
        return clientRepository.findByCpf(cpf)
                .map(clientResponseMapper::toDTO)
                .orElseThrow(
                    () -> new ClientCpfNotFoundException(cpf)
                );
    }

    @Transactional
    public ClientResponseDTO createClient(ClientRequestDTO clientRequestDTO) {
        if (clientRepository.findByCpf(clientRequestDTO.cpf()).isPresent()) {
            throw new ClientCpfAlreadyExistsException(clientRequestDTO.cpf());
        }

        if (!CPFUtil.isValidCPF(clientRequestDTO.cpf())) {
            throw new InvalidClientCpfException(clientRequestDTO.cpf());
        }

        String phone = clientRequestDTO.phone();

        if (phone != null && clientRepository.existsClientByPhone(phone)) {
            throw new ClientPhoneAlreadyExistsException(phone);
        }

        if (clientRepository.existsByEmail(clientRequestDTO.email())) {
            throw new ClientEmailAlreadyExistsException(clientRequestDTO.email());
        }

        Client client = clientRequestMapper.toClient(clientRequestDTO);
        client.setPassword(HashUtil.toHash(client.getPassword()));
        clientRepository.save(client);

        CartRequestDTO cartRequestDTO = new CartRequestDTO(null, client.getId());
        cartService.createCart(cartRequestDTO);
        return clientResponseMapper.toDTO(client);
    }

    public void removeClientById(UUID id) {
        if (!clientRepository.existsById(id)) {
            throw new ClientNotFoundException(id);
        }
        clientRepository.deleteById(id);
    }

    public void removeClientByCpf(String cpf) {
        if (clientRepository.findByCpf(cpf).isEmpty()) {
            throw new ClientCpfNotFoundException(cpf);
        }
        clientRepository.deleteByCpf(cpf);
    }

    public void updateClient(UUID id, ClientRequestDTO clientRequestDTO) {
        Client current = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));

        String cpf = clientRequestDTO.cpf();
        String phone = clientRequestDTO.phone();
        String email = clientRequestDTO.email();

        if (!Objects.equals(cpf, current.getCpf()) && clientRepository.findByCpf(cpf).isPresent()) {
            throw new ClientCpfAlreadyExistsException(cpf);
        }

        if (phone != null && !Objects.equals(phone, current.getPhone())
                && clientRepository.existsClientByPhone(phone)) {
            throw new ClientPhoneAlreadyExistsException(phone);
        }

        if (!Objects.equals(email, current.getEmail()) && clientRepository.existsClientByEmail(email)) {
            throw new ClientEmailAlreadyExistsException(email);
        }

        if (!CPFUtil.isValidCPF(cpf)) {
            throw new InvalidClientCpfException(cpf);
        }

        Client client = clientRequestMapper.toClient(clientRequestDTO);
        client.setPassword(HashUtil.toHash(client.getPassword()));

        clientRepository.updateClient(
            id,
            client.getCpf(),
            client.getName(),
            client.getEmail(),
            client.getPassword(),
            client.getBornYear(),
            client.getPhone()
        );
    }
}
