package io.github.henriquewegner.customer_api.web.mapper;


import io.github.henriquewegner.customer_api.domain.model.Customer;
import io.github.henriquewegner.customer_api.infrastructure.persistence.entities.CustomerEntity;
import io.github.henriquewegner.customer_api.web.dto.request.CustomerRequestDTO;
import io.github.henriquewegner.customer_api.web.dto.response.CustomerOrdersResponseDTO;
import io.github.henriquewegner.customer_api.web.dto.response.CustomerResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    Customer toDomain(CustomerRequestDTO dto);

    Customer toDomain(CustomerEntity entity);

    CustomerEntity toEntity(Customer customer);

    CustomerOrdersResponseDTO toDto(Customer customer);

    CustomerResponseDTO fromCustomerEntityToDto(CustomerEntity customerEntity);
}
