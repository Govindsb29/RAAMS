package com.restaurant.orderservice.dto;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {

    @NotNull(message = "Table number is required")
    @Min(value = 1, message = "Table number must be greater than 0")
    private Integer tableNumber;

    @Valid
    @NotEmpty(message = "Order must have at least one item")
    private List<CreateOrderItemRequest> items;

    private Long customerId;
}
