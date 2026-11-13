package com.ramu.lld.trafficsignal;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Traffic signal management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class TrafficSignalController {
    private final Map<String, SignalPhase> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public TrafficSignalController() {
        this(Clock.systemUTC());
    }

    public TrafficSignalController(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public SignalPhase setPhase(
            String junctionId, String approach, String durationSeconds) {
        String id = UUID.randomUUID().toString();
        SignalPhase record = new SignalPhase(
                id, junctionId, approach, durationSeconds,
                SignalPhase.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public SignalPhase advancePhase(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("signal not found: " + id);
            }
            if (current.status() != SignalPhase.Status.REQUESTED
                    && current.status() != SignalPhase.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new SignalPhase(
                    current.id(), current.junctionId(), current.approach(), current.durationSeconds(),
                    SignalPhase.Status.CONFIRMED, current.createdAt());
        });
    }

    public SignalPhase findById(String id) {
        SignalPhase record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("signal not found: " + id);
        return record;
    }

    public List<SignalPhase> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
