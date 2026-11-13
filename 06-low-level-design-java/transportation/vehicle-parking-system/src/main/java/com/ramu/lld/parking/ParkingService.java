package com.ramu.lld.parking;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Vehicle parking management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class ParkingService {
    private final Map<String, ParkingTicket> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public ParkingService() {
        this(Clock.systemUTC());
    }

    public ParkingService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public ParkingTicket parkVehicle(
            String vehicleNumber, String vehicleType, String slotId) {
        String id = UUID.randomUUID().toString();
        ParkingTicket record = new ParkingTicket(
                id, vehicleNumber, vehicleType, slotId,
                ParkingTicket.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public ParkingTicket releaseVehicle(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("parking not found: " + id);
            }
            if (current.status() != ParkingTicket.Status.REQUESTED
                    && current.status() != ParkingTicket.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new ParkingTicket(
                    current.id(), current.vehicleNumber(), current.vehicleType(), current.slotId(),
                    ParkingTicket.Status.CONFIRMED, current.createdAt());
        });
    }

    public ParkingTicket findById(String id) {
        ParkingTicket record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("parking not found: " + id);
        return record;
    }

    public List<ParkingTicket> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
