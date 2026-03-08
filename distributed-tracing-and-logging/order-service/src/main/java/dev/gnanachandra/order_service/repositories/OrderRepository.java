package dev.gnanachandra.order_service.repositories;

import dev.gnanachandra.order_service.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
