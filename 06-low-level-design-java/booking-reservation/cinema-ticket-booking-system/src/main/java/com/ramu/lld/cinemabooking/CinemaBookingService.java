package com.ramu.lld.cinemabooking;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Cinema ticket booking.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class CinemaBookingService {
    private final Map<String, SeatBooking> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public CinemaBookingService() {
        this(Clock.systemUTC());
    }

    public CinemaBookingService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public SeatBooking bookSeat(
            String customerId, String showId, String seatId) {
        String id = UUID.randomUUID().toString();
        SeatBooking record = new SeatBooking(
                id, customerId, showId, seatId,
                SeatBooking.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public SeatBooking confirmBooking(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("booking not found: " + id);
            }
            if (current.status() != SeatBooking.Status.REQUESTED
                    && current.status() != SeatBooking.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new SeatBooking(
                    current.id(), current.customerId(), current.showId(), current.seatId(),
                    SeatBooking.Status.CONFIRMED, current.createdAt());
        });
    }

    public SeatBooking findById(String id) {
        SeatBooking record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("booking not found: " + id);
        return record;
    }

    public List<SeatBooking> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
