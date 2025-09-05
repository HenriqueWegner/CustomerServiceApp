package io.github.henriquewegner.customer_api.web.dto.response;

public record CustomerResponseDTO(

        String id,
        String name,
        String email,
        String phoneNumber,
        String address
) {
}
