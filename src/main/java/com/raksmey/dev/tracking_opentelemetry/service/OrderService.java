package com.raksmey.dev.tracking_opentelemetry.service;

import com.raksmey.dev.tracking_opentelemetry.UserRspDto;

import java.util.concurrent.CompletableFuture;

public interface OrderService {

//    Order findById(Long id);

    String createOrder(String productId, int quantity);

    CompletableFuture<UserRspDto> genernateUserAsync();
}
