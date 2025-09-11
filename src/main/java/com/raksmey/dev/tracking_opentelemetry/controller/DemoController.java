package com.raksmey.dev.tracking_opentelemetry.controller;


import io.opentelemetry.instrumentation.annotations.WithSpan;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/demo")
@Slf4j
public class DemoController {

    private final Executor asyncExecutor;

    public DemoController(@Qualifier("async")  Executor asyncExecutor) {
        this.asyncExecutor = asyncExecutor;
    }

    // Production-grade chained endpoint
    @GetMapping("/chain")
    public String chainedEndpoint() {
        log.info("Chained endpoint called - transactionId: {}", generateTransactionId());

        try {
            stepOne();
            stepTwo();
            stepThree();
            externalServiceCall();

            var runAsync = CompletableFuture.runAsync(() -> {
                log.info("Run async test: {}", generateTransactionId());
            }, asyncExecutor);

            runAsync.whenComplete((__, throwable) -> {
                if (throwable != null) {
                    log.error("Run async test failed", throwable);
                    return;
                }
                log.info("Run async test completed");
            });


            return "Chained operations completed successfully!";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Operation interrupted", e);
            return "Operation interrupted";
        } catch (Exception e) {
            log.error("Chained operation failed", e);
            return "Operation failed";
        }
    }

    @WithSpan("step-one-processing")
    private void stepOne() throws InterruptedException {
        log.debug("Step one started - data validation");
        // Simulate business logic
        validateInputData();
        TimeUnit.MILLISECONDS.sleep(100 + ThreadLocalRandom.current().nextInt(50));
        log.debug("Step one completed");
    }

    @WithSpan("step-two-business-logic")
    private void stepTwo() throws InterruptedException {
        log.debug("Step two started - business processing");
        // Simulate complex business logic
        applyBusinessRules();
        transformData();
        TimeUnit.MILLISECONDS.sleep(200 + ThreadLocalRandom.current().nextInt(100));
        log.debug("Step two completed");
    }

    @WithSpan("step-three-persistence")
    private void stepThree() throws InterruptedException {
        log.debug("Step three started - data persistence");
        // Simulate database operations
        saveToDatabase();
        TimeUnit.MILLISECONDS.sleep(150 + ThreadLocalRandom.current().nextInt(75));
        log.debug("Step three completed");
    }

    @WithSpan("external-service-call")
    private void externalServiceCall() throws InterruptedException {
        log.debug("Calling external payment service");
        // Simulate external API call
        authenticate();
        processPayment();
        TimeUnit.MILLISECONDS.sleep(300 + ThreadLocalRandom.current().nextInt(150));
        log.debug("External service call completed");
    }

    // Additional methods to create more spans
    @WithSpan("validate-input-data")
    private void validateInputData() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(20);
    }

    @WithSpan("apply-business-rules")
    private void applyBusinessRules() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(40);
    }

    @WithSpan("transform-data")
    private void transformData() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(60);
    }

    @WithSpan("save-to-database")
    private void saveToDatabase() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(80);
    }

    @WithSpan("authenticate-external-service")
    private void authenticate() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(50);
    }

    @WithSpan("process-payment")
    private void processPayment() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(100);
    }

    private String generateTransactionId() {
        return Long.toHexString(System.currentTimeMillis());
    }

    // Additional production endpoints
    @GetMapping("/order-process")
    public String orderProcessing() {
        log.info("Order processing started");

        try {
            validateOrder();
            checkInventory();
            processPayment();
            updateInventory();
            sendConfirmation();

            return "Order processed successfully";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Order processing interrupted";
        }
    }

    @WithSpan("validate-order")
    private void validateOrder() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(100);
    }

    @WithSpan("check-inventory")
    private void checkInventory() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(150);
    }

    @WithSpan("update-inventory")
    private void updateInventory() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(120);
    }

    @WithSpan("send-confirmation")
    private void sendConfirmation() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(80);
    }
}