package com.raksmey.dev.tracking_opentelemetry.service;

public interface OrderService {

//    Order findById(Long id);

    String createOrder(String productId, int quantity);
}
