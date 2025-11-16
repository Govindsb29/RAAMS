package com.restaurant.orderservice.exception;

public class RestaurantDataNotFoundException extends RuntimeException {
    public RestaurantDataNotFoundException(String message) {
        super(message);
    }
}
