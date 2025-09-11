package com.raksmey.dev.tracking_opentelemetry.service.serviceImpl;


import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class EmailService {

    @Async
    public void sendConfirmationEmail(String orderId) {
        log.info("Sending confirmation email for order: {}", orderId);
        try {
            // Simulate email sending time
            TimeUnit.MILLISECONDS.sleep(300);
            log.info("Confirmation email sent for order: {}", orderId);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}