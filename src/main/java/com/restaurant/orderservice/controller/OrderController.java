package com.restaurant.orderservice.controller;

import com.restaurant.orderservice.dto.*;
import com.restaurant.orderservice.enums.OrderItemStatus;
import com.restaurant.orderservice.enums.OrderStatus;
import com.restaurant.orderservice.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Order Management", description = "APIs for managing restaurant orders and kitchen operations")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(summary = "Create a new order", description = "Creates a new dine-in order and generates KOT automatically")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Order created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request data"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        log.info("Received create order request for table: {}", request.getTableNumber());

        OrderResponse response = orderService.createOrder(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID", description = "Retrieves an order with all its items by order ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Order retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Order not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<OrderResponse> getOrderById(
            @Parameter(description = "Order ID") @PathVariable Long id) {

        log.info("Received get order request for ID: {}", id);

        OrderResponse response = orderService.getOrderById(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{orderId}")
    @Operation(summary = "Update an existing order", description = "Update order items and customer info")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable Long orderId,
            @Valid @RequestBody UpdateOrderRequest request) {

        OrderResponse response = orderService.updateOrder(orderId, request);
        return ResponseEntity.ok(response);
    }



    @PutMapping("/{orderId}/items/{itemId}/status")
    @Operation(summary = "Update order item status", 
               description = "Updates the status of a specific item in an order (used by kitchen staff)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Item status updated successfully"),
        @ApiResponse(responseCode = "404", description = "Order or item not found"),
        @ApiResponse(responseCode = "400", description = "Invalid status"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<OrderResponse> updateOrderItemStatus(
            @Parameter(description = "Order ID") @PathVariable Long orderId,
            @Parameter(description = "Order Item ID") @PathVariable Long itemId,
            @Parameter(description = "New status for the item") @RequestParam OrderItemStatus status) {

        log.info("Received update item status request - Order: {}, Item: {}, Status: {}", 
                orderId, itemId, status);

        OrderResponse response = orderService.updateOrderItemStatus(orderId, itemId, status);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all orders", description = "Retrieves all orders (optionally filtered by status)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Orders retrieved successfully"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<OrderResponse>> getAllOrders(
            @Parameter(description = "Filter by order status (optional)") 
            @RequestParam(required = false) OrderStatus status) {

        log.info("Received get all orders request with status filter: {}", status);

        List<OrderResponse> response;
        if (status != null) {
            response = orderService.getOrdersByStatus(status);
        } else {
            response = orderService.getAllOrders();
        }

        return ResponseEntity.ok(response);
    }
}
