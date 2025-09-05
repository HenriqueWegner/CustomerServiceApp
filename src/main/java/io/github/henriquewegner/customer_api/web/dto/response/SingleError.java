package io.github.henriquewegner.customer_api.web.dto.response;

public record SingleError(
        String field,
        String error) {
}
