package vti.dtn.order_service.service.impl;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vti.dtn.order_service.client.ProductClient.ProductInfo;
import vti.dtn.order_service.common.entity.cart.CartItem;
import vti.dtn.order_service.common.entity.order.Order;
import vti.dtn.order_service.common.entity.order.OrderStatus;
import vti.dtn.order_service.common.exception.EmptyCartException;
import vti.dtn.order_service.common.exception.InvalidOrderStatusException;
import vti.dtn.order_service.common.exception.OrderNotFoundException;
import vti.dtn.order_service.common.exception.ProductNotAvailableException;
import vti.dtn.order_service.common.response.OrderResponse;
import vti.dtn.order_service.repository.OrderRepository;
import vti.dtn.order_service.service.CartService;
import vti.dtn.order_service.service.OrderService;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    /** Custom metric -> /actuator/prometheus: microshop_orders_placed_total. */
    private static final String ORDERS_PLACED_METRIC = "microshop.orders.placed";

    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final MeterRegistry meterRegistry;

    /** Tao don tu gio hang. Gia lay MOI NHAT tu product-service (REST) roi "chup" lai vao order_item. */
    @Override
    @Transactional
    public OrderResponse checkout(String userId, String username) {
        List<CartItem> items = cartService.getItems(userId);
        if (items.isEmpty()) {
            throw new EmptyCartException();
        }

        Map<UUID, ProductInfo> products = cartService.loadProducts(items);
        Order order = new Order(userId, username);
        for (CartItem item : items) {
            ProductInfo p = products.get(item.getProductId());
            if (p == null || !p.active()) {
                throw new ProductNotAvailableException(item.getProductId());
            }
            order.addItem(p.id(), p.name(), p.price(), item.getQuantity());
        }

        orderRepository.save(order);
        cartService.clear(userId);
        meterRegistry.counter(ORDERS_PLACED_METRIC).increment();

        log.info("Order {} placed by {} total={}", order.getId(), username, order.getTotalAmount());
        return OrderResponse.from(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> findMine(String userId) {
        return orderRepository.findTop50ByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(OrderResponse::from)
                .toList();
    }

    /** Chi tim trong don CUA MINH: don cua nguoi khac -> 404 (khong lo la don do ton tai). */
    @Override
    @Transactional(readOnly = true)
    public OrderResponse find(UUID id, String userId) {
        return OrderResponse.from(getOrder(id, userId));
    }

    /**
     * Chuyen don sang PAYMENT_PROCESSING. Ket qua thanh toan (PAID / PAYMENT_FAILED) se do
     * payment-service bao ve sau (chua tich hop) -> client polling GET /api/orders/{id}.
     */
    @Override
    @Transactional
    public OrderResponse requestPayment(UUID id, String userId) {
        Order order = getOrder(id, userId);
        if (!order.moveTo(OrderStatus.PAYMENT_PROCESSING, null)) {
            throw new InvalidOrderStatusException(id, order.getStatus());
        }

        log.info("Order {} request payment {}", id, order.getTotalAmount());
        return OrderResponse.from(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return orderRepository.findTop100ByOrderByCreatedAtDesc().stream()
                .map(OrderResponse::from)
                .toList();
    }

    private Order getOrder(UUID id, String userId) {
        return orderRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }
}
