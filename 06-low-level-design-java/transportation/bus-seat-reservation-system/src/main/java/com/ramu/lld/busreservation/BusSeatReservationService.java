package com.ramu.lld.busreservation;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Bus seat reservation.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class BusSeatReservationService {
    private final Map<String, BusSeatBooking> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public BusSeatReservationService() {
        this(Clock.systemUTC());
    }

    public BusSeatReservationService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public BusSeatBooking reserveSeat(
            String passengerId, String routeId, String seatNumber) {
        String id = UUID.randomUUID().toString();
        BusSeatBooking record = new BusSeatBooking(
                id, passengerId, routeId, seatNumber,
                BusSeatBooking.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public BusSeatBooking confirmBooking(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("booking not found: " + id);
            }
            if (current.status() != BusSeatBooking.Status.REQUESTED
                    && current.status() != BusSeatBooking.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new BusSeatBooking(
                    current.id(), current.passengerId(), current.routeId(), current.seatNumber(),
                    BusSeatBooking.Status.CONFIRMED, current.createdAt());
        });
    }

    public BusSeatBooking findById(String id) {
        BusSeatBooking record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("booking not found: " + id);
        return record;
    }

    public List<BusSeatBooking> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
