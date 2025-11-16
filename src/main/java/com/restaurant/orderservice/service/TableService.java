package com.restaurant.orderservice.service;

import com.restaurant.orderservice.dto.AddTableRequest;
import com.restaurant.orderservice.entity.RestaurantTable;
import com.restaurant.orderservice.entity.TableReservation;
import com.restaurant.orderservice.exception.TableAlreadyExistsException;
import com.restaurant.orderservice.repository.RestaurantTableRepository;
import com.restaurant.orderservice.repository.TableReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TableService {

    private final RestaurantTableRepository repository;
    private final TableReservationRepository reservationRepository;


    public void occupyTable(Integer tableNumber) {
        RestaurantTable table = repository.findByTableNumber(tableNumber)
                .orElseThrow(() -> new RuntimeException("Table not found: " + tableNumber));
        table.setOccupied(true);
        repository.save(table);
    }
    public RestaurantTable addTable(AddTableRequest request) {
        // Optionally check for duplicates
        boolean exists = repository.findByTableNumber(request.getTableNumber()).isPresent();
        if (exists) {
            throw new TableAlreadyExistsException(request.getTableNumber());
        }

        RestaurantTable table = new RestaurantTable();
        table.setTableNumber(request.getTableNumber());
        table.setOccupied(request.getOccupied() != null ? request.getOccupied() : false);

        return repository.save(table);
    }

    public void freeTable(Integer tableNumber) {
        RestaurantTable table = repository.findByTableNumber(tableNumber)
                .orElseThrow(() -> new RuntimeException("Table not found: " + tableNumber));
        table.setOccupied(false);
        repository.save(table);
    }

    public List<RestaurantTable> getAllTables() {
        return repository.findAll();
    }


    public boolean isTableOccupied(Integer tableNumber) {
        return repository.findByTableNumber(tableNumber)
                .map(RestaurantTable::getOccupied)
                .orElseThrow(() -> new RuntimeException("Table not found: " + tableNumber));
    }



    // Reservation related logic
    public TableReservation createReservation(Integer tableNumber, Long customerId, OffsetDateTime start, OffsetDateTime end) {
        // Check availability
        List<TableReservation> conflicts = reservationRepository.findByTableNumberAndReservationStartLessThanAndReservationEndGreaterThan(
                tableNumber, end, start);
        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Table is already reserved for the requested time slot");
        }

        TableReservation reservation = TableReservation.builder()
                .tableNumber(tableNumber)
                .customerId(customerId)
                .reservationStart(start)
                .reservationEnd(end)
                .status("BOOKED")
                .build();

        return reservationRepository.save(reservation);
    }


    public List<TableReservation> listReservations() {
        return reservationRepository.findAll();
    }

    public void cancelReservation(Long reservationId) {
        TableReservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + reservationId));
        reservation.setStatus("CANCELLED");
        reservationRepository.save(reservation);
    }
}
