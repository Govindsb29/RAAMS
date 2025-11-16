package com.restaurant.orderservice.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderItemRequest {
//
//    @NotBlank(message = "Item name is required")
//    @Size(max = 100, message = "Item name cannot exceed 100 characters")
//    private String itemName;
//
//    @NotNull(message = "Quantity is required")
//    @Min(value = 1, message = "Quantity must be at least 1")
//    private Integer quantity;
//
//    private BigDecimal amount;

    private Long menuItemId;
    private int quantity;
}
