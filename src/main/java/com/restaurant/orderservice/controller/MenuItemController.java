package com.restaurant.orderservice.controller;

import com.restaurant.orderservice.dto.MenuItemRequestDTO;
import com.restaurant.orderservice.dto.MenuItemResponseDTO;
import com.restaurant.orderservice.dto.MenuItemUpdateDTO;
import com.restaurant.orderservice.service.MenuItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/menu-items"})
@Tag(
        name = "Menu Items",
        description = "API for managing restaurant menu items"
)
public class MenuItemController {
    private static final Logger logger = LoggerFactory.getLogger(MenuItemController.class);
    private final MenuItemService menuItemService;

    @Autowired
    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @GetMapping
    @Operation(
            summary = "Get all menu items",
            description = "Retrieve all menu items with pagination, sorting, and optional filters"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved menu items"
    )})
    public ResponseEntity<Page<MenuItemResponseDTO>> getAllMenuItems(@RequestParam(required = false) @Parameter(description = "Filter by vegetarian status: true=veg, false=non-veg") Boolean isVeg, @RequestParam(required = false) @Parameter(description = "Filter by category") String category, @RequestParam(name = "available",required = false) @Parameter(description = "Filter by availability") Boolean availability, @PageableDefault(size = 20,sort = {"id"},direction = Direction.ASC) @Parameter(description = "Pagination and sorting parameters") Pageable pageable) {
        logger.info("GET /api/menu-items - isVeg: {}, category: {}, available: {}, pageable: {}", new Object[]{isVeg, category, availability, pageable});
        Page<MenuItemResponseDTO> menuItems = this.menuItemService.getAllWithFilters(isVeg, category, availability, pageable);
        return ResponseEntity.ok(menuItems);
    }

    @GetMapping({"/{id}"})
    @Operation(
            summary = "Get menu item by ID",
            description = "Retrieve a specific menu item by its ID"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved menu item"
    ), @ApiResponse(
            responseCode = "404",
            description = "Menu item not found"
    )})
    public ResponseEntity<MenuItemResponseDTO> getMenuItemById(@PathVariable @Parameter(description = "Menu item ID") Long id) {
        logger.info("GET /api/menu-items/{}", id);
        MenuItemResponseDTO menuItem = this.menuItemService.findById(id);
        return ResponseEntity.ok(menuItem);
    }

    @PostMapping
    @Operation(
            summary = "Create a new menu item",
            description = "Create a new menu item"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "201",
            description = "Menu item created successfully"
    ), @ApiResponse(
            responseCode = "400",
            description = "Invalid input data"
    )})
    public ResponseEntity<MenuItemResponseDTO> createMenuItem(@RequestBody @Parameter(description = "Menu item data") @Valid MenuItemRequestDTO requestDTO) {
        logger.info("POST /api/menu-items - request: {}", requestDTO);
        MenuItemResponseDTO createdMenuItem = this.menuItemService.create(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMenuItem);
    }

    @PutMapping({"/{id}"})
    @Operation(
            summary = "Update a menu item",
            description = "Update an existing menu item by its ID. Only provided fields will be updated, others will remain unchanged."
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "Menu item updated successfully"
    ), @ApiResponse(
            responseCode = "404",
            description = "Menu item not found"
    ), @ApiResponse(
            responseCode = "400",
            description = "Invalid input data"
    )})
    public ResponseEntity<MenuItemResponseDTO> updateMenuItem(@PathVariable @Parameter(description = "Menu item ID") Long id, @RequestBody @Parameter(description = "Fields to update (only provided fields will be updated)") @Valid MenuItemUpdateDTO updateDTO) {
        logger.info("PUT /api/menu-items/{} - request: {}", id, updateDTO);
        MenuItemResponseDTO updatedMenuItem = this.menuItemService.update(id, updateDTO);
        return ResponseEntity.ok(updatedMenuItem);
    }

    @DeleteMapping({"/{id}"})
    @Operation(
            summary = "Delete a menu item",
            description = "Delete a menu item by its ID"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "204",
            description = "Menu item deleted successfully"
    ), @ApiResponse(
            responseCode = "404",
            description = "Menu item not found"
    )})
    public ResponseEntity<Void> deleteMenuItem(@PathVariable @Parameter(description = "Menu item ID") Long id) {
        logger.info("DELETE /api/menu-items/{}", id);
        this.menuItemService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
