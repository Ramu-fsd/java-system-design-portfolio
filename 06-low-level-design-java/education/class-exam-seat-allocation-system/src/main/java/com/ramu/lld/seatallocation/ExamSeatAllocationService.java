package com.ramu.lld.seatallocation;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Exam seat allocation.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class ExamSeatAllocationService {
    private final Map<String, ExamSeatAllocation> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public ExamSeatAllocationService() {
        this(Clock.systemUTC());
    }

    public ExamSeatAllocationService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public ExamSeatAllocation allocateSeat(
            String studentId, String examId, String seatId) {
        String id = UUID.randomUUID().toString();
        ExamSeatAllocation record = new ExamSeatAllocation(
                id, studentId, examId, seatId,
                ExamSeatAllocation.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public ExamSeatAllocation confirmAllocation(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("allocation not found: " + id);
            }
            if (current.status() != ExamSeatAllocation.Status.REQUESTED
                    && current.status() != ExamSeatAllocation.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new ExamSeatAllocation(
                    current.id(), current.studentId(), current.examId(), current.seatId(),
                    ExamSeatAllocation.Status.CONFIRMED, current.createdAt());
        });
    }

    public ExamSeatAllocation findById(String id) {
        ExamSeatAllocation record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("allocation not found: " + id);
        return record;
    }

    public List<ExamSeatAllocation> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
