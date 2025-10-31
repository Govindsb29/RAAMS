package com.restaurant.orderservice.repository;

import com.restaurant.orderservice.entity.OrderItem;
import com.restaurant.orderservice.enums.OrderItemStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByOrderId(Long orderId);

    List<OrderItem> findByItemStatus(OrderItemStatus status);

    List<OrderItem> findByOrderIdAndItemStatus(Long orderId, OrderItemStatus status);
}
