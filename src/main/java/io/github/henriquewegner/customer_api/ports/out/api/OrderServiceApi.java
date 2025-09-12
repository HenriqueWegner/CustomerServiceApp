package io.github.henriquewegner.customer_api.ports.out.api;


import io.github.henriquewegner.customer_api.web.dto.response.OrderApiResponseDTO;

import java.util.List;

public interface OrderServiceApi {

    List<OrderApiResponseDTO> findOrdersByCustomer(String id);
}
