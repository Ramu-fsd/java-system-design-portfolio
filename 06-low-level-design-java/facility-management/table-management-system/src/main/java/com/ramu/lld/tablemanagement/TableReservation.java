package com.ramu.lld.tablemanagement;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for table reservation.
 * State changes are performed by the domain service and represented by a new value.
 */
public record TableReservation(
        String id,
        String guestId,
        String tableId,
        String partySize,
        Status status,
        Instant createdAt
) {
    public TableReservation {
        id = requireText(id, "id");
        guestId = requireText(guestId, "guestId");
        tableId = requireText(tableId, "tableId");
        partySize = requireText(partySize, "partySize");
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
