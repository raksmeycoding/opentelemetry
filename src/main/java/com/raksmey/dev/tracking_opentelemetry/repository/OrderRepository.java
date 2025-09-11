package com.raksmey.dev.tracking_opentelemetry.repository;

import com.raksmey.dev.tracking_opentelemetry.dto.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // This method will be automatically implemented by Spring Data JPA
    // The @Query is optional but shows you can add custom queries
    @Query("SELECT o FROM Order o WHERE o.productId = :productId ORDER BY o.orderDate DESC")
    List<Order> findLatestByProductId(@Param("productId") String productId);

    // Custom save method that generates a business ID
    default String saveOrder(String productId, int quantity) {
        Order order = new Order();
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setOrderId("ORD-" + UUID.randomUUID().toString().substring(0, 8));

        Order savedOrder = save(order);
        return savedOrder.getOrderId();
    }

}