package io.github.henriquewegner.customer_api.infrastructure.persistence.adapters;

import io.github.henriquewegner.customer_api.domain.model.Customer;
import io.github.henriquewegner.customer_api.infrastructure.persistence.entities.CustomerEntity;
import io.github.henriquewegner.customer_api.infrastructure.persistence.repositories.CustomerRepositoryJpa;
import io.github.henriquewegner.customer_api.ports.out.repository.CustomerRepository;
import io.github.henriquewegner.customer_api.web.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CustomerRepositoryImpl implements CustomerRepository {

    private final CustomerRepositoryJpa customerRepositoryJpa;
    private final CustomerMapper customerMapper;

    @Override
    public Optional<CustomerEntity> findById(UUID id) {
        return customerRepositoryJpa.findById(id);
    }

    @Override
    public CustomerEntity save(Customer customer){
        CustomerEntity entity = customerMapper.toEntity(customer);
        return customerRepositoryJpa.save(entity);
    }

    @Override
    public Optional<CustomerEntity> findByEmail(String email) {
        return customerRepositoryJpa.findByEmail(email);
    }

    @Override
    public void deleteById(String id) {
        customerRepositoryJpa.deleteById(UUID.fromString(id));
    }


}
