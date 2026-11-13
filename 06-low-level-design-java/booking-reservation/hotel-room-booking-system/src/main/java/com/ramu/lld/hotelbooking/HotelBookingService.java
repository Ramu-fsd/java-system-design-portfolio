package com.ramu.lld.hotelbooking;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Hotel room booking.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class HotelBookingService {
    private final Map<String, RoomReservation> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public HotelBookingService() {
        this(Clock.systemUTC());
    }

    public HotelBookingService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public RoomReservation reserveRoom(
            String guestId, String roomType, String roomId) {
        String id = UUID.randomUUID().toString();
        RoomReservation record = new RoomReservation(
                id, guestId, roomType, roomId,
                RoomReservation.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public RoomReservation checkIn(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("reservation not found: " + id);
            }
            if (current.status() != RoomReservation.Status.REQUESTED
                    && current.status() != RoomReservation.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new RoomReservation(
                    current.id(), current.guestId(), current.roomType(), current.roomId(),
                    RoomReservation.Status.CONFIRMED, current.createdAt());
        });
    }

    public RoomReservation findById(String id) {
        RoomReservation record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("reservation not found: " + id);
        return record;
    }

    public List<RoomReservation> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
