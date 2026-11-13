package com.ramu.lld.hotelbooking;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for room reservation.
 * State changes are performed by the domain service and represented by a new value.
 */
public record RoomReservation(
        String id,
        String guestId,
        String roomType,
        String roomId,
        Status status,
        Instant createdAt
) {
    public RoomReservation {
        id = requireText(id, "id");
        guestId = requireText(guestId, "guestId");
        roomType = requireText(roomType, "roomType");
        roomId = requireText(roomId, "roomId");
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
