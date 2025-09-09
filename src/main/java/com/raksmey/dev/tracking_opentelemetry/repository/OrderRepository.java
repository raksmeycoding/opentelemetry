package com.raksmey.dev.tracking_opentelemetry.repository;

import com.raksmey.dev.tracking_opentelemetry.dto.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}