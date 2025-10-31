package com.restaurant.orderservice.repository;

import com.restaurant.orderservice.entity.TableReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Repository
public interface TableReservationRepository extends JpaRepository<TableReservation, Long> {

    // Find reservations for a table during a time window to check conflicts
    List<TableReservation> findByTableNumberAndReservationStartLessThanAndReservationEndGreaterThan(
            Integer tableNumber, OffsetDateTime end, OffsetDateTime start);
}

