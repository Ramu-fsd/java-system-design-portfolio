package com.ramu.lld.bedmanagement;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for bed allocation.
 * State changes are performed by the domain service and represented by a new value.
 */
public record BedAllocation(
        String id,
        String patientId,
        String wardId,
        String bedId,
        Status status,
        Instant createdAt
) {
    public BedAllocation {
        id = requireText(id, "id");
        patientId = requireText(patientId, "patientId");
        wardId = requireText(wardId, "wardId");
        bedId = requireText(bedId, "bedId");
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
