package com.ramu.lld.bankqueue;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for service token.
 * State changes are performed by the domain service and represented by a new value.
 */
public record ServiceToken(
        String id,
        String customerId,
        String serviceType,
        String counterId,
        Status status,
        Instant createdAt
) {
    public ServiceToken {
        id = requireText(id, "id");
        customerId = requireText(customerId, "customerId");
        serviceType = requireText(serviceType, "serviceType");
        counterId = requireText(counterId, "counterId");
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
