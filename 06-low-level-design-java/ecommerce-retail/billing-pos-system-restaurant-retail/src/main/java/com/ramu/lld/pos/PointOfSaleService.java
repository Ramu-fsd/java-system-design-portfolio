package com.ramu.lld.pos;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Retail and restaurant POS.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class PointOfSaleService {
    private final Map<String, Sale> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public PointOfSaleService() {
        this(Clock.systemUTC());
    }

    public PointOfSaleService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public Sale createSale(
            String cashierId, String sku, String quantity) {
        String id = UUID.randomUUID().toString();
        Sale record = new Sale(
                id, cashierId, sku, quantity,
                Sale.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public Sale completeSale(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("sale not found: " + id);
            }
            if (current.status() != Sale.Status.REQUESTED
                    && current.status() != Sale.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new Sale(
                    current.id(), current.cashierId(), current.sku(), current.quantity(),
                    Sale.Status.CONFIRMED, current.createdAt());
        });
    }

    public Sale findById(String id) {
        Sale record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("sale not found: " + id);
        return record;
    }

    public List<Sale> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
