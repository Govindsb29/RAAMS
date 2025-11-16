package com.restaurant.orderservice.dto;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderRequest {

    @NotNull(message = "Table number is required")
    private Integer tableNumber;

    private Long customerId;

    @NotNull(message = "Items list is required")
    private List<CreateOrderItemRequest> items;
}
