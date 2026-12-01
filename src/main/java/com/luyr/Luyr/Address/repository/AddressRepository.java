package com.luyr.Luyr.Address.repository;

import java.util.List;
import java.util.UUID;

import com.luyr.Luyr.Address.model.Address;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, UUID> {

    public List<Address> findByClientId(UUID id);
}
