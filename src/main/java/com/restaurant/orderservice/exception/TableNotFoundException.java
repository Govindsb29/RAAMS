package com.restaurant.orderservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Sends a 404 NOT FOUND response if thrown from a controller/service
@ResponseStatus(HttpStatus.NOT_FOUND)
public class TableNotFoundException extends RuntimeException {
    public TableNotFoundException(int tableNumber) {
        super("Table not found: " + tableNumber);
    }
}
