package com.restaurant.orderservice.dto;

import com.restaurant.orderservice.enums.OrderItemStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemResponse {

    private Long id;
    private String itemName;
    private Integer quantity;
    private OrderItemStatus itemStatus;
    private BigDecimal amount;
}
