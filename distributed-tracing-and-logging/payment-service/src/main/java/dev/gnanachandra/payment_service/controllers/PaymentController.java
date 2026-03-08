package dev.gnanachandra.payment_service.controllers;

import dev.gnanachandra.payment_service.dto.PaymentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/payments")
@Slf4j
public class PaymentController {

    private final Random random = new Random();

    @PostMapping
    public ResponseEntity<String> processPayment(@RequestBody PaymentRequest request) {

        log.info("Payment request received for orderId={}, amount={}", request.getOrderId(), request.getAmount());

        simulateRandomDelay();

        boolean success = random.nextBoolean();

        if (success) {
            log.info("Payment SUCCESS for orderId={}", request.getOrderId());
            return ResponseEntity.ok("Payment successful");
        } else {
            log.error("Payment FAILED for orderId={}", request.getOrderId());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Payment failed");
        }
    }

    private void simulateRandomDelay() {
        try {
            int delay = 500 + random.nextInt(1500); // 500ms – 2000ms
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
