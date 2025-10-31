package com.restaurant.orderservice.exception;

public class OrderItemNotFoundException extends RuntimeException {
    public OrderItemNotFoundException(String message) {
        super(message);
    }

    public OrderItemNotFoundException(Long itemId) {
        super("Order item not found with id: " + itemId);
    }
}
