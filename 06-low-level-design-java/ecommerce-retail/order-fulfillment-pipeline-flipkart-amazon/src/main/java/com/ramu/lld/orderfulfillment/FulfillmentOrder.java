package com.ramu.lld.orderfulfillment;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for fulfillment order.
 * State changes are performed by the domain service and represented by a new value.
 */
public record FulfillmentOrder(
        String id,
        String customerId,
        String orderId,
        String quantity,
        Status status,
        Instant createdAt
) {
    public FulfillmentOrder {
        id = requireText(id, "id");
        customerId = requireText(customerId, "customerId");
        orderId = requireText(orderId, "orderId");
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
