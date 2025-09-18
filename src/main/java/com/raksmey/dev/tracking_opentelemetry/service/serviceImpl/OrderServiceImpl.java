package com.raksmey.dev.tracking_opentelemetry.service.serviceImpl;


import com.raksmey.dev.tracking_opentelemetry.UserRspDto;
import com.raksmey.dev.tracking_opentelemetry.repository.OrderRepository;
import com.raksmey.dev.tracking_opentelemetry.service.OrderService;
import dev.raksmey.util.RandomUserUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final RandomUserUtil randomUserUtil;
    private final RestTemplate restTemplate;
    private final InventoryService inventoryService;
    private final EmailService emailService;
    private final Executor asyncExecutor;


    public OrderServiceImpl(OrderRepository orderRepository,
                            RandomUserUtil randomUserUtil,
                            RestTemplate restTemplate, InventoryService inventoryService, EmailService emailService, @Qualifier("AsyncExecutor") Executor asyncExecutor) {
        this.orderRepository = orderRepository;
        this.randomUserUtil = randomUserUtil;
        this.restTemplate = restTemplate;
        this.inventoryService = inventoryService;
        this.emailService = emailService;
        this.asyncExecutor = asyncExecutor;
    }

    @Override
    public String createOrder(String productId, int quantity) {
        log.info("Creating order for product: {}, quantity: {}", productId, quantity);

        // Simulate some business logic
        validateOrder(productId, quantity);

        // Check inventory (this will be a separate span)
        boolean inStock = inventoryService.checkInventory(productId, quantity);

        if (!inStock) {
            throw new RuntimeException("Product out of stock");
        }

        // Process payment (simulate external API call)
        processPayment(productId, quantity);

        // Save to database (this will be another separate span)
        String orderId = orderRepository.saveOrder(productId, quantity);

        // Send confirmation email (async operation)
        emailService.sendConfirmationEmail(orderId);

        return orderId;
    }

    private void validateOrder(String productId, int quantity) {
        log.debug("Validating order...");
        try {
            // Simulate validation logic
            TimeUnit.MILLISECONDS.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void processPayment(String productId, int quantity) {
        log.debug("Processing payment...");
        try {
            // Simulate payment processing time
            TimeUnit.MILLISECONDS.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

//    public Order findById(Long id) {
//        // Create a main span for the entire method
//        Span mainSpan = tracer.spanBuilder("OrderService.findById")
//                .startSpan();
//
//        try (Scope scope = mainSpan.makeCurrent()) {
//            // Span 1: Generate random user
//            Span userSpan = tracer.spanBuilder("generateRandomUser")
//                    .startSpan();
//            try (Scope userScope = userSpan.makeCurrent()) {
//                randomUserService.generateRandomUser();
//                Thread.sleep(new Random().nextInt(50)); // Simulate work
//            } finally {
//                userSpan.end();
//            }
//
//            // Span 2: First database call
//            Span dbSpan1 = tracer.spanBuilder("database.findById-1")
//                    .startSpan();
//            try (Scope dbScope1 = dbSpan1.makeCurrent()) {
//                orderRepository.findById(id).orElse(null);
//                Thread.sleep(new Random().nextInt(100));
//            } finally {
//                dbSpan1.end();
//            }
//
//            // Span 3: External API call (simulated)
//            Span apiSpan = tracer.spanBuilder("externalAPI.validation")
//                    .startSpan();
//            try (Scope apiScope = apiSpan.makeCurrent()) {
//                // Simulate external API call
//                simulateExternalApiCall();
//                Thread.sleep(new Random().nextInt(200));
//            } finally {
//                apiSpan.end();
//            }
//
//            // Span 4: Second database call with different ID
//            Span dbSpan2 = tracer.spanBuilder("database.findById-2")
//                    .startSpan();
//            try (Scope dbScope2 = dbSpan2.makeCurrent()) {
//                orderRepository.findById(id + 1000L).orElse(null);
//                Thread.sleep(new Random().nextInt(80));
//            } finally {
//                dbSpan2.end();
//            }
//
//            // Span 5: Complex processing
//            Span processingSpan = tracer.spanBuilder("orderProcessing")
//                    .startSpan();
//            try (Scope processingScope = processingSpan.makeCurrent()) {
//                processOrderData();
//                Thread.sleep(new Random().nextInt(150));
//            } finally {
//                processingSpan.end();
//            }
//
//            // Span 6: Final database call (the actual return)
//            Span finalDbSpan = tracer.spanBuilder("database.finalFind")
//                    .startSpan();
//            try (Scope finalDbScope = finalDbSpan.makeCurrent()) {
//                return orderRepository.findById(id)
//                        .orElseThrow(() -> new IllegalArgumentException("Invalid id: %d".formatted(id)));
//            } finally {
//                finalDbSpan.end();
//            }
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            mainSpan.recordException(e);
//            throw new RuntimeException("Operation interrupted", e);
//        } catch (Exception e) {
//            mainSpan.recordException(e);
//            throw e;
//        } finally {
//            mainSpan.end();
//        }
//    }
//
//    private void simulateExternalApiCall() {
//        Span span = tracer.spanBuilder("simulateExternalApiCall")
//                .startSpan();
//        try (Scope scope = span.makeCurrent()) {
//            // Simulate API call logic
//            Span validationSpan = tracer.spanBuilder("api.validationCheck")
//                    .startSpan();
//            try (Scope validationScope = validationSpan.makeCurrent()) {
//                Thread.sleep(new Random().nextInt(50));
//            } finally {
//                validationSpan.end();
//            }
//
//            Span transformSpan = tracer.spanBuilder("api.dataTransformation")
//                    .startSpan();
//            try (Scope transformScope = transformSpan.makeCurrent()) {
//                Thread.sleep(new Random().nextInt(30));
//            } finally {
//                transformSpan.end();
//            }
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            span.recordException(e);
//        } finally {
//            span.end();
//        }
//    }
//
//    private void processOrderData() {
//        Span span = tracer.spanBuilder("processOrderData")
//                .startSpan();
//        try (Scope scope = span.makeCurrent()) {
//            // Nested processing spans
//            Span calcSpan = tracer.spanBuilder("processing.calculations")
//                    .startSpan();
//            try (Scope calcScope = calcSpan.makeCurrent()) {
//                Thread.sleep(new Random().nextInt(40));
//            } finally {
//                calcSpan.end();
//            }
//
//            Span transformSpan = tracer.spanBuilder("processing.dataTransformation")
//                    .startSpan();
//            try (Scope transformScope = transformSpan.makeCurrent()) {
//                Thread.sleep(new Random().nextInt(60));
//            } finally {
//                transformSpan.end();
//            }
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            span.recordException(e);
//        } finally {
//            span.end();
//        }
//    }

    @Override
    public CompletableFuture<UserRspDto> genernateUserAsync() {
        return CompletableFuture.supplyAsync(() -> {
            log.info("*** Generating user async ***");
            return new UserRspDto();
        }, asyncExecutor);
    }
}