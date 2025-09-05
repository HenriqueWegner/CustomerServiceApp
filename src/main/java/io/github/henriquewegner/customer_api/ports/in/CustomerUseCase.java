package io.github.henriquewegner.customer_api.ports.in;

import io.github.henriquewegner.customer_api.web.dto.request.CustomerRequestDTO;
import io.github.henriquewegner.customer_api.web.dto.response.CustomerResponseDTO;

import java.util.Optional;
import java.util.UUID;

public interface CustomerUseCase {

    UUID createCustomer(CustomerRequestDTO customerRequestDTO);

    Optional<CustomerResponseDTO> findCustomer(String id);

//    Optional<CustomerOrdersResponseDTO> findCustomerOrders(String id);


}
