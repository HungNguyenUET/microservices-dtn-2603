package vti.dtn.order_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vti.dtn.order_service.common.response.OrderResponse;
import vti.dtn.order_service.service.OrderService;

import java.util.List;

/**
 * API quan tri (chi ADMIN, xem SecurityConfig):
 * <pre>
 * GET /api/admin/orders     200     100 don moi nhat cua tat ca user
 * </pre>
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/orders")
public class AdminOrderController {
    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> all() {
        return orderService.findAll();
    }
}
