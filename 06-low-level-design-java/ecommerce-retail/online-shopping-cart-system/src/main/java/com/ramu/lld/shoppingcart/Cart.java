package com.ramu.lld.shoppingcart;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for cart.
 * State changes are performed by the domain service and represented by a new value.
 */
public record Cart(
        String id,
        String customerId,
        String productId,
        String quantity,
        Status status,
        Instant createdAt
) {
    public Cart {
        id = requireText(id, "id");
        customerId = requireText(customerId, "customerId");
        productId = requireText(productId, "productId");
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
