package io.github.henriquewegner.customer_api.web.controller;


import io.github.henriquewegner.customer_api.ports.in.CustomerUseCase;
import io.github.henriquewegner.customer_api.web.dto.request.CustomerRequestDTO;
import io.github.henriquewegner.customer_api.web.dto.response.CustomerResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customers")
@Slf4j
@Tag(name = "Customers")
public class CustomerController implements GenericController{

    private final CustomerUseCase customerUseCase;

    @PostMapping
//    @PreAuthorize("hasRole(@environment.getProperty('security.roles.admin-access'))")
    @Operation(summary = "Save", description="Save new customer.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Registered with success."),
            @ApiResponse(responseCode = "422", description = "Validation error."),
    })
    public ResponseEntity<Void> save(@RequestBody @Valid CustomerRequestDTO customerRequestDTO){
        log.info("Creating new customer named: {}", customerRequestDTO.name());

        UUID customerId = customerUseCase.createCustomer(customerRequestDTO);
        URI location = gerarHeaderLocation(customerId);

        return ResponseEntity.created(location).build();
    }

    @GetMapping("{id}")
    @PreAuthorize("hasRole(@environment.getProperty('security.roles.admin-access'))")
    @Operation(summary = "Find", description="Find customer.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Customer found."),
            @ApiResponse(responseCode = "404", description = "Customer not found."),
    })
    public ResponseEntity<CustomerResponseDTO> findCustomer(@PathVariable String id){
        log.info("Finding customer by id: {}", id);

        return customerUseCase.findCustomer(id)
                .map(ResponseEntity::ok)
                .orElseGet(ResponseEntity.notFound()::build);
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole(@environment.getProperty('security.roles.admin-access'))")
    @Operation(summary = "Delete", description="Delete customer.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Customer deleted."),
            @ApiResponse(responseCode = "409", description = "Orders exist for this customer."),
    })
    public ResponseEntity<CustomerResponseDTO> deleteCustomer(@PathVariable String id){
        log.info("Deleting customer by id: {}", id);
        customerUseCase.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }


}
