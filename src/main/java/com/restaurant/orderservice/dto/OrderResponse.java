package com.restaurant.orderservice.dto;

import com.restaurant.orderservice.enums.OrderStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private Integer tableNumber;
    private LocalDateTime createdAt;
    private OrderStatus status;
    private BigDecimal itemsTotalAmount;
    private BigDecimal totalAmount;
    private BigDecimal sgstAmount;
    private BigDecimal cgstAmount;
    private BigDecimal serviceTaxAmount;
    private Long customerId;
    private List<OrderItemResponse> items;
}
