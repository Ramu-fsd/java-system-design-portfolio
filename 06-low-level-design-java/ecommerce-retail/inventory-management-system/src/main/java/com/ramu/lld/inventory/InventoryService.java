package com.ramu.lld.inventory;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Inventory management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class InventoryService {
    private final Map<String, StockItem> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public InventoryService() {
        this(Clock.systemUTC());
    }

    public InventoryService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public StockItem receiveStock(
            String sku, String warehouseId, String quantity) {
        String id = UUID.randomUUID().toString();
        StockItem record = new StockItem(
                id, sku, warehouseId, quantity,
                StockItem.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public StockItem reserveStock(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("inventory not found: " + id);
            }
            if (current.status() != StockItem.Status.REQUESTED
                    && current.status() != StockItem.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new StockItem(
                    current.id(), current.sku(), current.warehouseId(), current.quantity(),
                    StockItem.Status.CONFIRMED, current.createdAt());
        });
    }

    public StockItem findById(String id) {
        StockItem record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("inventory not found: " + id);
        return record;
    }

    public List<StockItem> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
