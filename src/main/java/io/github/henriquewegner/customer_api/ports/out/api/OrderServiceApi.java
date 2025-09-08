package io.github.henriquewegner.customer_api.ports.out.api;


import io.github.henriquewegner.customer_api.domain.model.Order;

import java.util.List;

public interface OrderServiceApi {

    List<Order> findOrdersByCustomer(String id);
}
