package com.restaurant.orderservice.dto;

import jakarta.persistence.GeneratedValue;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddTableRequest {
    private Integer tableNumber;
    private Boolean occupied = false;
}
