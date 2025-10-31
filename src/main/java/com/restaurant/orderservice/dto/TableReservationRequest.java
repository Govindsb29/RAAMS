package com.restaurant.orderservice.dto;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class TableReservationRequest {

    private Integer tableNumber;
    private Long customerId;
    private OffsetDateTime reservationStart;
    private OffsetDateTime reservationEnd;
}
