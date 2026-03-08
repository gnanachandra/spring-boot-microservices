package dev.gnanachandra.order_service.services;

import dev.gnanachandra.order_service.clients.PaymentClient;
import dev.gnanachandra.order_service.dto.CreateOrderRequest;
import dev.gnanachandra.order_service.dto.PaymentRequest;
import dev.gnanachandra.order_service.models.Order;
import dev.gnanachandra.order_service.repositories.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import dev.gnanachandra.order_service.exceptions.DownstreamServiceException;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;

    private final PaymentClient paymentClient;

    private final static Random random = new Random();

    public OrderService(OrderRepository orderRepository, PaymentClient paymentClient) {
        this.orderRepository = orderRepository;
        this.paymentClient = paymentClient;
    }

    public Order createOrder(CreateOrderRequest request) {
        Order order = new Order();
        order.setProduct(request.getProduct());
        order.setQuantity(request.getQuantity());
        order.setStatus("CREATED");
        log.info("Order Created!");

        String responseFromPaymentService;
        try {
            responseFromPaymentService = paymentClient
                    .processPayment(new PaymentRequest(random.nextLong(), random.nextDouble()))
                    .getBody();
        } catch (Exception ex) {
            log.error("Error while calling payment-service", ex);
            throw new DownstreamServiceException(
                    "payment-service",
                    500,
                    "Failed to process payment",
                    ex.getMessage(),
                    ex
            );
        }

        log.info("Response From payment service : {}", responseFromPaymentService);

        return orderRepository.save(order);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new dev.gnanachandra.order_service.exceptions.OrderNotFoundException(id));
    }

    public java.util.List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
