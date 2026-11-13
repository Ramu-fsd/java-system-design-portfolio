package com.ramu.lld.busreservation;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for bus seat booking.
 * State changes are performed by the domain service and represented by a new value.
 */
public record BusSeatBooking(
        String id,
        String passengerId,
        String routeId,
        String seatNumber,
        Status status,
        Instant createdAt
) {
    public BusSeatBooking {
        id = requireText(id, "id");
        passengerId = requireText(passengerId, "passengerId");
        routeId = requireText(routeId, "routeId");
        seatNumber = requireText(seatNumber, "seatNumber");
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(createdAt, "createdAt");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }

    public enum Status {
        REQUESTED, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED
    }
}
