package com.ramu.lld.warehouseslot;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for slot assignment.
 * State changes are performed by the domain service and represented by a new value.
 */
public record SlotAssignment(
        String id,
        String itemId,
        String warehouseId,
        String slotId,
        Status status,
        Instant createdAt
) {
    public SlotAssignment {
        id = requireText(id, "id");
        itemId = requireText(itemId, "itemId");
        warehouseId = requireText(warehouseId, "warehouseId");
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
