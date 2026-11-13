package com.ramu.lld.callcenter;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Call center queue management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class CallCenterQueueService {
    private final Map<String, CallTicket> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public CallCenterQueueService() {
        this(Clock.systemUTC());
    }

    public CallCenterQueueService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public CallTicket enqueueCall(
            String customerId, String skill, String agentId) {
        String id = UUID.randomUUID().toString();
        CallTicket record = new CallTicket(
                id, customerId, skill, agentId,
                CallTicket.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public CallTicket assignNext(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("call not found: " + id);
            }
            if (current.status() != CallTicket.Status.REQUESTED
                    && current.status() != CallTicket.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new CallTicket(
                    current.id(), current.customerId(), current.skill(), current.agentId(),
                    CallTicket.Status.CONFIRMED, current.createdAt());
        });
    }

    public CallTicket findById(String id) {
        CallTicket record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("call not found: " + id);
        return record;
    }

    public List<CallTicket> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
