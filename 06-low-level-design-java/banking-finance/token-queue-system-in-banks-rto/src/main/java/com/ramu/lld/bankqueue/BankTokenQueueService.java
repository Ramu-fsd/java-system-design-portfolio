package com.ramu.lld.bankqueue;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Bank branch token queue.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class BankTokenQueueService {
    private final Map<String, ServiceToken> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public BankTokenQueueService() {
        this(Clock.systemUTC());
    }

    public BankTokenQueueService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public ServiceToken issueToken(
            String customerId, String serviceType, String counterId) {
        String id = UUID.randomUUID().toString();
        ServiceToken record = new ServiceToken(
                id, customerId, serviceType, counterId,
                ServiceToken.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public ServiceToken callNext(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("queue not found: " + id);
            }
            if (current.status() != ServiceToken.Status.REQUESTED
                    && current.status() != ServiceToken.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new ServiceToken(
                    current.id(), current.customerId(), current.serviceType(), current.counterId(),
                    ServiceToken.Status.CONFIRMED, current.createdAt());
        });
    }

    public ServiceToken findById(String id) {
        ServiceToken record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("queue not found: " + id);
        return record;
    }

    public List<ServiceToken> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
