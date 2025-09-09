package com.raksmey.dev.tracking_opentelemetry.controller;


import com.raksmey.dev.tracking_opentelemetry.dto.Order;
import com.raksmey.dev.tracking_opentelemetry.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;

    @GetMapping("/{id}")
    public Order findById(@PathVariable Long id) {
        return new Order(id, 1L, ZonedDateTime.now(), BigDecimal.TEN);
//        return this.orderRepository.findById(id)
//                .orElseThrow(() -> new IllegalArgumentException("Invalid id: %d".formatted(id)));
    }
}
