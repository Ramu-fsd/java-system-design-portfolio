package com.ramu.lld.tablemanagement;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Restaurant table management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class TableManagementService {
    private final Map<String, TableReservation> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public TableManagementService() {
        this(Clock.systemUTC());
    }

    public TableManagementService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public TableReservation reserveTable(
            String guestId, String tableId, String partySize) {
        String id = UUID.randomUUID().toString();
        TableReservation record = new TableReservation(
                id, guestId, tableId, partySize,
                TableReservation.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public TableReservation seatGuests(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("reservation not found: " + id);
            }
            if (current.status() != TableReservation.Status.REQUESTED
                    && current.status() != TableReservation.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new TableReservation(
                    current.id(), current.guestId(), current.tableId(), current.partySize(),
                    TableReservation.Status.CONFIRMED, current.createdAt());
        });
    }

    public TableReservation findById(String id) {
        TableReservation record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("reservation not found: " + id);
        return record;
    }

    public List<TableReservation> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
