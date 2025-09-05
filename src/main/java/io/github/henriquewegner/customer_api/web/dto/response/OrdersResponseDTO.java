package io.github.henriquewegner.customer_api.web.dto.response;

import io.github.henriquewegner.customer_api.domain.enums.Currency;
import io.github.henriquewegner.customer_api.domain.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrdersResponseDTO(
        UUID id,
        List<OrderItemResponseDTO> items,
        Currency currency,
        PaymentResponseDTO payment,
        OrderStatus status,
        ShippingAddressResponseDTO shippingAddress,
        ShippingResponseDTO shipping,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String idempotencyKey
) {
}
