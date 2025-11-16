package com.restaurant.orderservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class TableAlreadyExistsException extends RuntimeException {
    public TableAlreadyExistsException(int tableNumber) {
        super("Table already exists: " + tableNumber);
    }
}
