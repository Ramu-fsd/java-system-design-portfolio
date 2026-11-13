package com.ramu.lld.inventory;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for stock item.
 * State changes are performed by the domain service and represented by a new value.
 */
public record StockItem(
        String id,
        String sku,
        String warehouseId,
        String quantity,
        Status status,
        Instant createdAt
) {
    public StockItem {
        id = requireText(id, "id");
        sku = requireText(sku, "sku");
        warehouseId = requireText(warehouseId, "warehouseId");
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
