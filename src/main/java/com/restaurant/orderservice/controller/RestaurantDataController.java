package com.restaurant.orderservice.controller;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//


import com.restaurant.orderservice.dto.RestaurantDataRequestDTO;
import com.restaurant.orderservice.dto.RestaurantDataResponseDTO;
import com.restaurant.orderservice.dto.RestaurantDataUpdateDTO;
import com.restaurant.orderservice.service.RestaurantDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/restaurant"})
@Tag(
        name = "Restaurant Profile",
        description = "API for managing restaurant profile information"
)
public class RestaurantDataController {
    private static final Logger logger = LoggerFactory.getLogger(RestaurantDataController.class);
    private final RestaurantDataService restaurantDataService;

    @Autowired
    public RestaurantDataController(RestaurantDataService restaurantDataService) {
        this.restaurantDataService = restaurantDataService;
    }

    @GetMapping
    @Operation(
            summary = "Get restaurant profile",
            description = "Retrieve the restaurant profile details"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved restaurant profile"
    ), @ApiResponse(
            responseCode = "404",
            description = "Restaurant profile not found"
    )})
    public ResponseEntity<RestaurantDataResponseDTO> getRestaurantProfile() {
        logger.info("GET /api/restaurant - Getting restaurant profile");
        RestaurantDataResponseDTO restaurant = this.restaurantDataService.getRestaurantDetails();
        return ResponseEntity.ok(restaurant);
    }

    @GetMapping({"/exists"})
    @Operation(
            summary = "Check if restaurant profile exists",
            description = "Check if a restaurant profile has been created"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "Successfully checked restaurant existence"
    )})
    public ResponseEntity<Boolean> checkRestaurantExists() {
        logger.info("GET /api/restaurant/exists - Checking if restaurant exists");
        boolean exists = this.restaurantDataService.restaurantExists();
        return ResponseEntity.ok(exists);
    }

    @PostMapping
    @Operation(
            summary = "Create restaurant profile",
            description = "Create a new restaurant profile (only allowed if none exists)"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "201",
            description = "Restaurant profile created successfully"
    ), @ApiResponse(
            responseCode = "400",
            description = "Invalid input data or restaurant already exists"
    )})
    public ResponseEntity<RestaurantDataResponseDTO> createRestaurantProfile(@RequestBody @Parameter(description = "Restaurant profile data") @Valid RestaurantDataRequestDTO requestDTO) {
        logger.info("POST /api/restaurant - Creating restaurant profile: {}", requestDTO);
        RestaurantDataResponseDTO createdRestaurant = this.restaurantDataService.createRestaurant(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRestaurant);
    }

    @PutMapping
    @Operation(
            summary = "Update restaurant profile",
            description = "Update the existing restaurant profile. Only provided fields will be updated, others will remain unchanged."
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "Restaurant profile updated successfully"
    ), @ApiResponse(
            responseCode = "404",
            description = "Restaurant profile not found"
    ), @ApiResponse(
            responseCode = "400",
            description = "Invalid input data"
    )})
    public ResponseEntity<RestaurantDataResponseDTO> updateRestaurantProfile(@RequestBody @Parameter(description = "Fields to update (only provided fields will be updated)") @Valid RestaurantDataUpdateDTO updateDTO) {
        logger.info("PUT /api/restaurant - Updating restaurant profile: {}", updateDTO);
        RestaurantDataResponseDTO updatedRestaurant = this.restaurantDataService.updateRestaurant(updateDTO);
        return ResponseEntity.ok(updatedRestaurant);
    }
}
