package com.ramu.lld.warehouseslot;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Warehouse slot management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class WarehouseSlotService {
    private final Map<String, SlotAssignment> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public WarehouseSlotService() {
        this(Clock.systemUTC());
    }

    public WarehouseSlotService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public SlotAssignment assignSlot(
            String itemId, String warehouseId, String slotId) {
        String id = UUID.randomUUID().toString();
        SlotAssignment record = new SlotAssignment(
                id, itemId, warehouseId, slotId,
                SlotAssignment.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public SlotAssignment releaseSlot(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("slot not found: " + id);
            }
            if (current.status() != SlotAssignment.Status.REQUESTED
                    && current.status() != SlotAssignment.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new SlotAssignment(
                    current.id(), current.itemId(), current.warehouseId(), current.slotId(),
                    SlotAssignment.Status.CONFIRMED, current.createdAt());
        });
    }

    public SlotAssignment findById(String id) {
        SlotAssignment record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("slot not found: " + id);
        return record;
    }

    public List<SlotAssignment> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
