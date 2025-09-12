package io.github.henriquewegner.customer_api.infrastructure.integration;

import io.github.henriquewegner.customer_api.web.dto.response.OrderApiResponseDTO;
import io.github.henriquewegner.customer_api.ports.out.api.OrderServiceApi;
import io.github.henriquewegner.customer_api.web.common.exceptions.ApiIntegrationException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderServiceApiImpl implements OrderServiceApi {

    private final String CLIENT_REGISTRATION_ID = "orders-client";

    @Value("${api.url.orders}")
    private String ORDERS_API_URL;

    private final OAuth2ApiClient apiClient;

    @Override
    public List<OrderApiResponseDTO> findOrdersByCustomer(String id) {
        try{
            return apiClient.callApi(CLIENT_REGISTRATION_ID,
                    ORDERS_API_URL + id,
                    new ParameterizedTypeReference<List<OrderApiResponseDTO>>() {});
        }catch(RuntimeException e){
        throw new ApiIntegrationException("Orders API not available.");
    }
    }
}
