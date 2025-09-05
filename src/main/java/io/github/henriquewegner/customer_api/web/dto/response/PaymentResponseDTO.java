package io.github.henriquewegner.customer_api.web.dto.response;

import io.github.henriquewegner.customer_api.domain.enums.PaymentMethod;
import io.github.henriquewegner.customer_api.domain.enums.PaymentStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentResponseDTO(
        UUID id,
        PaymentMethod method,
        PaymentStatus paymentStatus,
        String cardToken,
        BigDecimal amount
) {
}
