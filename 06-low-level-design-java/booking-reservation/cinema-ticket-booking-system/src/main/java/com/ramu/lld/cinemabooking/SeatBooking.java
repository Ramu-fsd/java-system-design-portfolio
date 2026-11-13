package com.ramu.lld.cinemabooking;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for seat booking.
 * State changes are performed by the domain service and represented by a new value.
 */
public record SeatBooking(
        String id,
        String customerId,
        String showId,
        String seatId,
        Status status,
        Instant createdAt
) {
    public SeatBooking {
        id = requireText(id, "id");
        customerId = requireText(customerId, "customerId");
        showId = requireText(showId, "showId");
        seatId = requireText(seatId, "seatId");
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
