package io.github.henriquewegner.customer_api.web.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ShippingResponseDTO(
        String carrier,
        BigDecimal price,
        LocalDate estimatedDelivery,
        String cepOrigin,
        String cepDestination
) {
}
