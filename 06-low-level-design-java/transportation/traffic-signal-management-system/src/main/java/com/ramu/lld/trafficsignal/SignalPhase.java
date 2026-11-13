package com.ramu.lld.trafficsignal;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for signal phase.
 * State changes are performed by the domain service and represented by a new value.
 */
public record SignalPhase(
        String id,
        String junctionId,
        String approach,
        String durationSeconds,
        Status status,
        Instant createdAt
) {
    public SignalPhase {
        id = requireText(id, "id");
        junctionId = requireText(junctionId, "junctionId");
        approach = requireText(approach, "approach");
        durationSeconds = requireText(durationSeconds, "durationSeconds");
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
