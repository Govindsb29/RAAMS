package com.restaurant.orderservice.service;

import com.restaurant.orderservice.dto.*;
import com.restaurant.orderservice.entity.*;
import com.restaurant.orderservice.enums.OrderItemStatus;
import com.restaurant.orderservice.enums.OrderStatus;
import com.restaurant.orderservice.exception.OrderItemNotFoundException;
import com.restaurant.orderservice.exception.OrderNotFoundException;
import com.restaurant.orderservice.exception.TableNotFoundException;
import com.restaurant.orderservice.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final MenuItemRepository menuItemRepository;
    private final RestaurantTableRepository restaurantTableRepository;
    private final RestaurantDataRepository restaurantDataRepository;


    private static final BigDecimal SGST_RATE = new BigDecimal("0.09"); // 9%
    private static final BigDecimal CGST_RATE = new BigDecimal("0.09"); // 9%

    public OrderResponse createOrder(CreateOrderRequest request) {
        int tableNumber = request.getTableNumber();

        // Find the table
        RestaurantTable table = restaurantTableRepository.findByTableNumber(tableNumber)
                .orElseThrow(() -> new TableNotFoundException(tableNumber));

        // Check if occupied
        if (Boolean.TRUE.equals(table.getOccupied())) {
            throw new RuntimeException("Table " + tableNumber + " is currently occupied");
            // Or throw custom TableOccupiedException for better error handling
        }

        // Set table as occupied
        table.setOccupied(true);
        restaurantTableRepository.save(table);

        log.info("Table {} marked as occupied.", tableNumber);
        log.info("Creating new order for table: {}", request.getTableNumber());

        // Create order entity
        Order order = Order.builder()
                .tableNumber(request.getTableNumber())
                .customerId(request.getCustomerId())
                .status(OrderStatus.NEW)
                .totalAmount(BigDecimal.ZERO)
                .build();

        // Fetch order items using IDs from menu
        List<OrderItem> orderItems = request.getItems().stream()
                .map(itemRequest -> {
                    MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
                            .orElseThrow(() -> new RuntimeException("Menu item not found: " + itemRequest.getMenuItemId()));

                    return OrderItem.builder()
                            .order(order)
                            .menuItemId(menuItem.getId())
                            .itemName(menuItem.getName())
                            .quantity(itemRequest.getQuantity())
                            .amount(menuItem.getPrice()) // always fetched from db
                            .itemStatus(OrderItemStatus.RECEIVED)
                            .build();
                })
                .collect(Collectors.toList());

        order.setItems(orderItems);

        // Calculate total amount
        // Calculate total of items (food amount excluding tax)
        BigDecimal itemsTotal = orderItems.stream()
                .map(item -> item.getAmount().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

// Set the food items total separately
        order.setItemsTotalAmount(itemsTotal);

// Calculate SGST and CGST
        BigDecimal sgstAmount = itemsTotal.multiply(SGST_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal cgstAmount = itemsTotal.multiply(CGST_RATE).setScale(2, RoundingMode.HALF_UP);

// Fetch and calculate service tax as before
        Double serviceTaxPercentDouble = restaurantDataRepository.findFirstRestaurant()
                .map(RestaurantData::getServiceTaxPercent)
                .orElse(0.0);
        BigDecimal serviceTaxPercent = BigDecimal.valueOf(serviceTaxPercentDouble / 100);

        BigDecimal serviceTaxAmount = itemsTotal.multiply(serviceTaxPercent).setScale(2, RoundingMode.HALF_UP);

// Calculate total amount including all taxes
        BigDecimal totalAmount = itemsTotal.add(sgstAmount).add(cgstAmount).add(serviceTaxAmount);

        order.setTotalAmount(totalAmount);
        order.setSgstAmount(sgstAmount);
        order.setCgstAmount(cgstAmount);
        order.setServiceTaxAmount(serviceTaxAmount);


        // Save order (cascade will save items)
        Order savedOrder = orderRepository.save(order);

        generateKitchenOrderTicket(savedOrder);

        log.info("Order created successfully with ID: {}", savedOrder.getId());
        return mapToOrderResponse(savedOrder);
    }

    @Transactional
    public OrderResponse updateOrder(Long orderId, UpdateOrderRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        // Update basic fields
        order.setTableNumber(request.getTableNumber());
        order.setCustomerId(request.getCustomerId());

        // Map menuItemIds from request for easier lookup
        List<CreateOrderItemRequest> updatedItems = request.getItems();

        // Remove items not in updated request
        Set<Long> updatedMenuItemIds = updatedItems.stream()
                .map(CreateOrderItemRequest::getMenuItemId)
                .collect(Collectors.toSet());

        List<OrderItem> itemsToRemove = order.getItems().stream()
                .filter(item -> !updatedMenuItemIds.contains(item.getMenuItemId()))
                .collect(Collectors.toList());

        order.getItems().removeAll(itemsToRemove);
        orderItemRepository.deleteAll(itemsToRemove);

        // Add or update items from request
        for (CreateOrderItemRequest newItem : updatedItems) {
            // Try to find existing item
            OrderItem existingItem = order.getItems().stream()
                    .filter(i -> i.getMenuItemId().equals(newItem.getMenuItemId()))
                    .findFirst()
                    .orElse(null);

            if (existingItem != null) {
                // Update quantity and amount
                existingItem.setQuantity(newItem.getQuantity());
                MenuItem menuItem = menuItemRepository.findById(newItem.getMenuItemId())
                        .orElseThrow(() -> new RuntimeException("Menu item not found with id " + newItem.getMenuItemId()));
                existingItem.setAmount(menuItem.getPrice());
                orderItemRepository.save(existingItem);
            } else {
                // Add new order item
                MenuItem menuItem = menuItemRepository.findById(newItem.getMenuItemId())
                        .orElseThrow(() -> new RuntimeException("Menu item not found with id " + newItem.getMenuItemId()));

                OrderItem orderItem = OrderItem.builder()
                        .order(order)
                        .menuItemId(menuItem.getId())
                        .itemName(menuItem.getName())
                        .quantity(newItem.getQuantity())
                        .amount(menuItem.getPrice())
                        .itemStatus(OrderItemStatus.RECEIVED)
                        .build();
                order.getItems().add(orderItem);
                orderItemRepository.save(orderItem);
            }
        }

        // Recalculate totals and taxes
        BigDecimal itemsTotal = order.getItems().stream()
                .map(item -> item.getAmount().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setItemsTotalAmount(itemsTotal);

        BigDecimal sgstAmount = itemsTotal.multiply(SGST_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal cgstAmount = itemsTotal.multiply(CGST_RATE).setScale(2, RoundingMode.HALF_UP);
        Double serviceTaxPercentDouble = restaurantDataRepository.findFirstRestaurant()
                .map(RestaurantData::getServiceTaxPercent)
                .orElse(0.0);
        BigDecimal serviceTaxPercent = BigDecimal.valueOf(serviceTaxPercentDouble / 100);
        BigDecimal serviceTaxAmount = itemsTotal.multiply(serviceTaxPercent).setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalAmount = itemsTotal.add(sgstAmount).add(cgstAmount).add(serviceTaxAmount);

        order.setSgstAmount(sgstAmount);
        order.setCgstAmount(cgstAmount);
        order.setServiceTaxAmount(serviceTaxAmount);
        order.setTotalAmount(totalAmount);

        orderRepository.save(order);

        // Return updated response DTO
        return mapToOrderResponse(orderRepository.findByIdWithItems(orderId));
    }



    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long orderId) {
        log.info("Retrieving order with ID: {}", orderId);

        Order order = orderRepository.findByIdWithItems(orderId);
        if (order == null) {
            throw new OrderNotFoundException(orderId);
        }

        return mapToOrderResponse(order);
    }

    public OrderResponse updateOrderItemStatus(Long orderId, Long itemId, OrderItemStatus newStatus) {
        log.info("Updating order item {} status to {} for order {}", itemId, newStatus, orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        OrderItem orderItem = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new OrderItemNotFoundException(itemId));

        // Verify item belongs to order
        if (!orderItem.getOrder().getId().equals(orderId)) {
            throw new OrderItemNotFoundException("Item " + itemId + " does not belong to order " + orderId);
        }

        // Update item status
        orderItem.setItemStatus(newStatus);
        orderItemRepository.save(orderItem);

        // Update order status based on item statuses
        updateOrderStatus(order);

        // Refresh order with items
        Order updatedOrder = orderRepository.findByIdWithItems(orderId);
        return mapToOrderResponse(updatedOrder);
    }

    private void generateKitchenOrderTicket(Order order) {
        log.info("Generating Kitchen Order Ticket for order: {}", order.getId());

        // Update order status to KOT_GENERATED
        order.setStatus(OrderStatus.KOT_GENERATED);
        orderRepository.save(order);

        // In a real system, this would:
        // 1. Send notification to kitchen
        // 2. Print KOT ticket
        // 3. Update kitchen display system
        // 4. Send real-time notifications

        log.info("Kitchen Order Ticket generated for order: {} (Table: {})", 
                order.getId(), order.getTableNumber());
    }

    private void updateOrderStatus(Order order) {
        List<OrderItem> items = order.getItems();

        if (items.isEmpty()) {
            return;
        }

        boolean allReady = items.stream()
                .allMatch(item -> item.getItemStatus() == OrderItemStatus.READY);

        boolean anyPreparing = items.stream()
                .anyMatch(item -> item.getItemStatus() == OrderItemStatus.PREPARING);

        if (allReady) {
            order.setStatus(OrderStatus.READY);
        } else if (anyPreparing) {
            order.setStatus(OrderStatus.IN_PROGRESS);
        }

        orderRepository.save(order);
        log.info("Updated order {} status to {}", order.getId(), order.getStatus());
    }

    private OrderResponse mapToOrderResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(item -> OrderItemResponse.builder()
                        .id(item.getId())
                        .itemName(item.getItemName())
                        .quantity(item.getQuantity())
                        .itemStatus(item.getItemStatus())
                        .amount(item.getAmount())
                        .build())
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .id(order.getId())
                .tableNumber(order.getTableNumber())
                .createdAt(order.getCreatedAt())
                .status(order.getStatus())
                .itemsTotalAmount(order.getItemsTotalAmount())
                .totalAmount(order.getTotalAmount())
                .sgstAmount(order.getSgstAmount())
                .cgstAmount(order.getCgstAmount())
                .serviceTaxAmount(order.getServiceTaxAmount())
                .customerId(order.getCustomerId())
                .items(itemResponses)
                .build();
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        log.info("Retrieving all orders");

        return orderRepository.findAll().stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByStatus(OrderStatus status) {
        log.info("Retrieving orders with status: {}", status);

        return orderRepository.findByStatus(status).stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }
}
