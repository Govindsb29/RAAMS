package com.restaurant.orderservice.controller;

import com.restaurant.orderservice.dto.TableReservationRequest;
import com.restaurant.orderservice.entity.TableReservation;
import com.restaurant.orderservice.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class TableReservationController {

    private final TableService tableService;

    @PostMapping
    public ResponseEntity<TableReservation> createReservation(@RequestBody TableReservationRequest request) {
        TableReservation reservation = tableService.createReservation(
                request.getTableNumber(),
                request.getCustomerId(),
                request.getReservationStart(),
                request.getReservationEnd());
        return ResponseEntity.ok(reservation);
    }

    @GetMapping
    public ResponseEntity<List<TableReservation>> listReservations() {
        List<TableReservation> reservations = tableService.listReservations();
        return ResponseEntity.ok(reservations);
    }

    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long reservationId) {
        tableService.cancelReservation(reservationId);
        return ResponseEntity.noContent().build();
    }
}
