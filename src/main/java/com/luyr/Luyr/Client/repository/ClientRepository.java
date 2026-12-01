package com.luyr.Luyr.Client.repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import jakarta.transaction.Transactional;

import com.luyr.Luyr.Client.model.Client;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.Nullable;

public interface ClientRepository extends JpaRepository<Client, UUID> {

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Transactional
    @Query("""
        UPDATE Client c SET
        c.cpf = COALESCE(:cpf, c.cpf),
        c.name = COALESCE(:name, c.name),
        c.email = COALESCE(:email, c.email),
        c.bornYear = COALESCE(:bornYear, c.bornYear),
        c.password = COALESCE(:password, c.password),
        c.phone = COALESCE(:phone, c.phone)
        WHERE c.id = :id
        """)
    int updateClient(
        @Param("id") UUID id,
        @Param("cpf") @Nullable String cpf,
        @Param("name") @Nullable String name,
        @Param("email") @Nullable String email,
        @Param("password") @Nullable String password,
        @Param("bornYear") @Nullable LocalDate bornYear,
        @Param("phone") @Nullable String phone);

    public Optional<Client> findByCpf(String cpf);

    boolean existsClientByPhone(String phone);

    boolean existsByEmail(String email);

    @Transactional
    void deleteByCpf(String cpf);

    boolean existsClientByEmail(String email);
}
