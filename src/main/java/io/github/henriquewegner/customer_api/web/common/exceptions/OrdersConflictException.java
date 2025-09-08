package io.github.henriquewegner.customer_api.web.common.exceptions;

public class OrdersConflictException extends RuntimeException {
    public OrdersConflictException(String message) {
        super(message);
    }
}
