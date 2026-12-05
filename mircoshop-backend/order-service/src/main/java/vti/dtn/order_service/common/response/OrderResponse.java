package vti.dtn.order_service.common.response;

import vti.dtn.order_service.common.entity.order.Order;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(UUID id, String status, BigDecimal totalAmount, String failureReason,
                            List<OrderItemResponse> items, Instant createdAt, Instant updatedAt, String username) {
    public static OrderResponse from(Order o) {
        return new OrderResponse(o.getId(), o.getStatus().name(), o.getTotalAmount(), o.getFailureReason(),
                o.getItems().stream().map(OrderItemResponse::from).toList(),
                o.getCreatedAt(), o.getUpdatedAt(), o.getUsername());
    }
}
