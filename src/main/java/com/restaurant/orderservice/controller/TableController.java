package com.restaurant.orderservice.controller;

import com.restaurant.orderservice.dto.AddTableRequest;
import com.restaurant.orderservice.entity.RestaurantTable;
import com.restaurant.orderservice.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tables")
@RequiredArgsConstructor
public class TableController {

    private final TableService tableService;


    @PutMapping("/{tableNumber}/occupy")
    public ResponseEntity<Void> occupyTable(@PathVariable Integer tableNumber) {
        tableService.occupyTable(tableNumber);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{tableNumber}/free")
    public ResponseEntity<Void> freeTable(@PathVariable Integer tableNumber) {
        tableService.freeTable(tableNumber);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{tableNumber}/status")
    public ResponseEntity<Boolean> isTableOccupied(@PathVariable Integer tableNumber) {
        return ResponseEntity.ok(tableService.isTableOccupied(tableNumber));
    }

    @PostMapping
    public ResponseEntity<RestaurantTable> addTable(@RequestBody AddTableRequest request) {
        RestaurantTable created = tableService.addTable(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<RestaurantTable>> getAllTables() {
        return ResponseEntity.ok(tableService.getAllTables());
    }

}
