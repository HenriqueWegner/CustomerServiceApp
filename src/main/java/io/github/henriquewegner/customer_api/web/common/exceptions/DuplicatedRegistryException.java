package io.github.henriquewegner.customer_api.web.common.exceptions;

public class DuplicatedRegistryException extends RuntimeException {
    public DuplicatedRegistryException(String message) {
        super(message);
    }
}
