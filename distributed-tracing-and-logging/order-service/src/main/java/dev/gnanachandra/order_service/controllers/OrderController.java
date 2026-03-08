package dev.gnanachandra.order_service.controllers;

import dev.gnanachandra.order_service.dto.CreateOrderRequest;
import dev.gnanachandra.order_service.models.Order;
import dev.gnanachandra.order_service.services.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody CreateOrderRequest request) {
        log.info("Create Order Request Received with request product: {}", request.getProduct());
        Order order = orderService.createOrder(request);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        log.info("Get Order Request Received for id={}", id);
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<java.util.List<Order>> getAllOrders() {
        log.info("Get All Orders Request Received");
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}
