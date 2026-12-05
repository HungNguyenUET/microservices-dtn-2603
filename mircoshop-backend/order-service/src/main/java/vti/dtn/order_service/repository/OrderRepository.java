package vti.dtn.order_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vti.dtn.order_service.common.entity.order.Order;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    List<Order> findTop50ByUserIdOrderByCreatedAtDesc(String userId);

    Optional<Order> findByIdAndUserId(UUID id, String userId);

    List<Order> findTop100ByOrderByCreatedAtDesc();
}
