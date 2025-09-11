package com.raksmey.dev.tracking_opentelemetry.controller;


import com.raksmey.dev.tracking_opentelemetry.dto.Order;
import com.raksmey.dev.tracking_opentelemetry.service.OrderService;
import com.raksmey.dev.tracking_opentelemetry.service.serviceImpl.PaymentService;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final PaymentService paymentService;



    @GetMapping("/{id}")
    public Order findById(@PathVariable Long id) {
//        return this.orderService.findById(id);
        return null;
    }

    @PostMapping
    public String createOrder(@RequestParam String productId,
                              @RequestParam int quantity) {
        return orderService.createOrder(productId, quantity);
    }

    @GetMapping("/{orderId}")
    public String getOrderStatus(@PathVariable String orderId) {
        return "Order " + orderId + " is being processed";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam String userId, @RequestParam String productId) {
        Span span = Span.current();
        span.setAttribute("user.id", userId);
        span.setAttribute("product.id", productId);

        log.info("Checkout started for user={} product={}", userId, productId);

        try {
            paymentService.processPayment(userId, productId);
            span.setStatus(StatusCode.OK);
            log.info("Checkout success user={} product={}", userId, productId);
            return "Order placed successfully";
        } catch (Exception e) {
            span.recordException(e);
            span.setStatus(StatusCode.ERROR, "Checkout failed");
            log.error("Checkout failed user={} product={} reason={}", userId, productId, e.getMessage());
            throw e;
        }
    }
}
