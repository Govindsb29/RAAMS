package com.restaurant.orderservice.dto;

import com.restaurant.orderservice.enums.OrderItemStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateItemStatusRequest {

    @NotNull(message = "Status is required")
    private OrderItemStatus status;
}
