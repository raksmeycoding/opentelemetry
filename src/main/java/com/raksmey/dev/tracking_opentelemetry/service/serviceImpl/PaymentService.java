package com.raksmey.dev.tracking_opentelemetry.service.serviceImpl;


import io.opentelemetry.instrumentation.annotations.WithSpan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    @WithSpan("process-payment")
    public void processPayment(String userId, String productId) {
        log.info("Processing payment for user={} product={}", userId, productId);

        if ("fail".equalsIgnoreCase(productId)) {
            throw new RuntimeException("Simulated payment failure");
        }

        try {
            Thread.sleep(200); // simulate external payment API
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("Payment success for user={} product={}", userId, productId);
    }
}

