package com.raksmey.dev.tracking_opentelemetry.service.serviceImpl;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class InventoryService {

    public boolean checkInventory(String productId, int quantity) {
        log.info("Checking inventory for product: {}", productId);
        try {
            // Simulate database call or external service call
            TimeUnit.MILLISECONDS.sleep(150);
            return quantity <= 10; // Simple inventory check
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
}