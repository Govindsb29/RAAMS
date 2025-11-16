package com.restaurant.orderservice.service;


import com.restaurant.orderservice.dto.RestaurantDataRequestDTO;
import com.restaurant.orderservice.dto.RestaurantDataResponseDTO;
import com.restaurant.orderservice.dto.RestaurantDataUpdateDTO;

public interface RestaurantDataService {
    RestaurantDataResponseDTO getRestaurantDetails();

    RestaurantDataResponseDTO createRestaurant(RestaurantDataRequestDTO requestDTO);

    RestaurantDataResponseDTO updateRestaurant(RestaurantDataUpdateDTO updateDTO);

    boolean restaurantExists();
}
