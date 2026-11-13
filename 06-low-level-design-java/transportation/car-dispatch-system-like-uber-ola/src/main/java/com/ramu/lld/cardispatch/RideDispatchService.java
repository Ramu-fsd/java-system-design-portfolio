package com.ramu.lld.cardispatch;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Ride dispatch platform.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class RideDispatchService {
    private final Map<String, RideRequest> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public RideDispatchService() {
        this(Clock.systemUTC());
    }

    public RideDispatchService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public RideRequest requestRide(
            String riderId, String pickupZone, String driverId) {
        String id = UUID.randomUUID().toString();
        RideRequest record = new RideRequest(
                id, riderId, pickupZone, driverId,
                RideRequest.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public RideRequest assignDriver(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("ride not found: " + id);
            }
            if (current.status() != RideRequest.Status.REQUESTED
                    && current.status() != RideRequest.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new RideRequest(
                    current.id(), current.riderId(), current.pickupZone(), current.driverId(),
                    RideRequest.Status.CONFIRMED, current.createdAt());
        });
    }

    public RideRequest findById(String id) {
        RideRequest record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("ride not found: " + id);
        return record;
    }

    public List<RideRequest> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
