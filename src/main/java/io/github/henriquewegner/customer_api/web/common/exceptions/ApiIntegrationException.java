package io.github.henriquewegner.customer_api.web.common.exceptions;

public class ApiIntegrationException extends RuntimeException {
    public ApiIntegrationException(String message) {
        super(message);
    }
}
