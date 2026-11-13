package com.ramu.lld.orderfulfillment;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Order fulfillment pipeline.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class OrderFulfillmentService {
    private final Map<String, FulfillmentOrder> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public OrderFulfillmentService() {
        this(Clock.systemUTC());
    }

    public OrderFulfillmentService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public FulfillmentOrder acceptOrder(
            String customerId, String orderId, String quantity) {
        String id = UUID.randomUUID().toString();
        FulfillmentOrder record = new FulfillmentOrder(
                id, customerId, orderId, quantity,
                FulfillmentOrder.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public FulfillmentOrder dispatchOrder(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("order not found: " + id);
            }
            if (current.status() != FulfillmentOrder.Status.REQUESTED
                    && current.status() != FulfillmentOrder.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new FulfillmentOrder(
                    current.id(), current.customerId(), current.orderId(), current.quantity(),
                    FulfillmentOrder.Status.CONFIRMED, current.createdAt());
        });
    }

    public FulfillmentOrder findById(String id) {
        FulfillmentOrder record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("order not found: " + id);
        return record;
    }

    public List<FulfillmentOrder> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
