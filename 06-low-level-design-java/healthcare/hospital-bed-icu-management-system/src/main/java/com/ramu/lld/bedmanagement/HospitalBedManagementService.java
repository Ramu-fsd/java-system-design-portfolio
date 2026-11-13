package com.ramu.lld.bedmanagement;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Hospital bed and ICU management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class HospitalBedManagementService {
    private final Map<String, BedAllocation> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public HospitalBedManagementService() {
        this(Clock.systemUTC());
    }

    public HospitalBedManagementService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public BedAllocation allocateBed(
            String patientId, String wardId, String bedId) {
        String id = UUID.randomUUID().toString();
        BedAllocation record = new BedAllocation(
                id, patientId, wardId, bedId,
                BedAllocation.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public BedAllocation dischargePatient(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("allocation not found: " + id);
            }
            if (current.status() != BedAllocation.Status.REQUESTED
                    && current.status() != BedAllocation.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new BedAllocation(
                    current.id(), current.patientId(), current.wardId(), current.bedId(),
                    BedAllocation.Status.CONFIRMED, current.createdAt());
        });
    }

    public BedAllocation findById(String id) {
        BedAllocation record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("allocation not found: " + id);
        return record;
    }

    public List<BedAllocation> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
