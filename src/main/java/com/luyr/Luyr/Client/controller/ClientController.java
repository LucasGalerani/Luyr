package com.luyr.Luyr.Client.controller;

import java.net.URI;
import java.util.UUID;

import com.luyr.Luyr.Client.dto.ClientRequestDTO;
import com.luyr.Luyr.Client.dto.ClientResponseDTO;
import com.luyr.Luyr.Client.service.ClientService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clients")
public class ClientController {
    private final ClientService clientService;

    @Autowired
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllClients(@RequestParam(value = "cpf", required = false) String cpf) {
        var dtos = (cpf == null)
                ? clientService.getAllClients()
                : clientService.getClientByCpf(cpf);

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ClientResponseDTO> getClientById(@PathVariable("id") UUID id) {
        ClientResponseDTO dto = clientService.getClientById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/new")
    public ResponseEntity<ClientResponseDTO> createClient(@RequestBody @Valid ClientRequestDTO clientRequestDTO) {
        ClientResponseDTO dto = clientService.createClient(clientRequestDTO);
        URI location = URI.create("/clients/get/" + dto.id());
        return ResponseEntity
                .created(location)
                .body(dto);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> removeClientById(@PathVariable UUID id) {
        clientService.removeClientById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/remove/cpf/{cpf}")
    public ResponseEntity<Void> removeClientByCpf(@PathVariable String cpf) {
        clientService.removeClientByCpf(cpf);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Void> updateClientById(@RequestBody @Valid ClientRequestDTO client,
                                                 @PathVariable UUID id) {
        clientService.updateClient(id, client);
        return ResponseEntity.noContent().build();
    }
}
