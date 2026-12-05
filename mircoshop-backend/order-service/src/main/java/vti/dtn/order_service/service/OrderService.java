package vti.dtn.order_service.service;

import vti.dtn.order_service.common.response.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    OrderResponse checkout(String userId, String username);

    List<OrderResponse> findMine(String userId);

    OrderResponse find(UUID id, String userId);

    OrderResponse requestPayment(UUID id, String userId);

    List<OrderResponse> findAll();
}
