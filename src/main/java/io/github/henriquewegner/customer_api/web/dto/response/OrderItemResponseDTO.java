package io.github.henriquewegner.customer_api.web.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemResponseDTO(
        UUID id,
        String sku,
        Integer quantity,
        BigDecimal unitPrice
) {
}
