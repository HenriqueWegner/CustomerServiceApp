package io.github.henriquewegner.customer_api.ports.out.repository;

import io.github.henriquewegner.customer_api.domain.model.Customer;
import io.github.henriquewegner.customer_api.infrastructure.persistence.entities.CustomerEntity;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository {
    Optional<CustomerEntity> findById(UUID id);
    CustomerEntity save(Customer customer);
    Optional<CustomerEntity> findByEmail(String email);
    void deleteById(String id);
}
