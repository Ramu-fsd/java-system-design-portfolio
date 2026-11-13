package com.ramu.lld.parking;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for parking ticket.
 * State changes are performed by the domain service and represented by a new value.
 */
public record ParkingTicket(
        String id,
        String vehicleNumber,
        String vehicleType,
        String slotId,
        Status status,
        Instant createdAt
) {
    public ParkingTicket {
        id = requireText(id, "id");
        vehicleNumber = requireText(vehicleNumber, "vehicleNumber");
        vehicleType = requireText(vehicleType, "vehicleType");
        slotId = requireText(slotId, "slotId");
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
