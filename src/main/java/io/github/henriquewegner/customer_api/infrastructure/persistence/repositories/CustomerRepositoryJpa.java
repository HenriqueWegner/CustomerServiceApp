package io.github.henriquewegner.customer_api.infrastructure.persistence.repositories;

import io.github.henriquewegner.customer_api.infrastructure.persistence.entities.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepositoryJpa extends JpaRepository<CustomerEntity, UUID>{

    Optional<CustomerEntity> findByEmail(String email);
}
