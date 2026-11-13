package com.ramu.lld.pos;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for sale.
 * State changes are performed by the domain service and represented by a new value.
 */
public record Sale(
        String id,
        String cashierId,
        String sku,
        String quantity,
        Status status,
        Instant createdAt
) {
    public Sale {
        id = requireText(id, "id");
        cashierId = requireText(cashierId, "cashierId");
        sku = requireText(sku, "sku");
        quantity = requireText(quantity, "quantity");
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
