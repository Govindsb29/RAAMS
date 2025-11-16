package com.restaurant.orderservice.repository;

import com.restaurant.orderservice.entity.RestaurantData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RestaurantDataRepository extends JpaRepository<RestaurantData, Long> {

    Optional<RestaurantData> findByEmail(String email);

    Optional<RestaurantData> findByGstNo(String gstNo);

    Optional<RestaurantData> findByFssaiNo(String fssaiNo);

    @Query("SELECT r FROM RestaurantData r ORDER BY r.id LIMIT 1")
    Optional<RestaurantData> findFirstRestaurant();

    @Query("SELECT COUNT(r) FROM RestaurantData r")
    long countRestaurants();
}
