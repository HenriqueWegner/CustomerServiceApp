package io.github.henriquewegner.customer_api.application;

import io.github.henriquewegner.customer_api.domain.model.Customer;
import io.github.henriquewegner.customer_api.web.dto.response.OrderApiResponseDTO;
import io.github.henriquewegner.customer_api.infrastructure.persistence.entities.CustomerEntity;
import io.github.henriquewegner.customer_api.ports.in.CustomerUseCase;
import io.github.henriquewegner.customer_api.ports.out.api.OrderServiceApi;
import io.github.henriquewegner.customer_api.ports.out.repository.CustomerRepository;
import io.github.henriquewegner.customer_api.web.common.exceptions.DuplicatedRegistryException;
import io.github.henriquewegner.customer_api.web.common.exceptions.OrdersConflictException;
import io.github.henriquewegner.customer_api.web.dto.request.CustomerRequestDTO;
import io.github.henriquewegner.customer_api.web.dto.response.CustomerResponseDTO;
import io.github.henriquewegner.customer_api.web.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerUseCaseImpl implements CustomerUseCase {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final OrderServiceApi orderServiceApi;


    @Override
    @Transactional
    public UUID createCustomer(CustomerRequestDTO customerRequestDTO) {

        Customer customer = customerMapper.toDomain(customerRequestDTO);

        checkIfCustomerExists(customer);

        CustomerEntity savedEntity = customerRepository.save(customer);

        return savedEntity.getId();

    }

    @Override
    public Optional<CustomerResponseDTO> findCustomer(String id) {

        return customerRepository.findById(UUID.fromString(id))
                .map(customerMapper::fromCustomerEntityToDto);

    }

    @Override
    public void deleteCustomer(String id) {
        List<OrderApiResponseDTO> ordersList = orderServiceApi.findOrdersByCustomer(id);

        if(ordersList.isEmpty()){
            customerRepository.deleteById(id);
        }else{
            throw new OrdersConflictException("This customer has orders, it can't be deleted.");
        }

    }

    private void checkIfCustomerExists(Customer customer) {
        Optional<CustomerEntity> customerEntity = customerRepository.findByEmail(customer.getEmail());
        if(customerEntity.isPresent()){
            throw new DuplicatedRegistryException("This email has already been registered.");
        }
    }


}
