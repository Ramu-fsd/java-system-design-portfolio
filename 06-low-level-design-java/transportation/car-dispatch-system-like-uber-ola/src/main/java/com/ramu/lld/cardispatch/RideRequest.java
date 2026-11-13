package com.ramu.lld.cardispatch;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for ride request.
 * State changes are performed by the domain service and represented by a new value.
 */
public record RideRequest(
        String id,
        String riderId,
        String pickupZone,
        String driverId,
        Status status,
        Instant createdAt
) {
    public RideRequest {
        id = requireText(id, "id");
        riderId = requireText(riderId, "riderId");
        pickupZone = requireText(pickupZone, "pickupZone");
        driverId = requireText(driverId, "driverId");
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
