package com.ramu.lld.attendance;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Student attendance management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class AttendanceService {
    private final Map<String, AttendanceRecord> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public AttendanceService() {
        this(Clock.systemUTC());
    }

    public AttendanceService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public AttendanceRecord markPresent(
            String studentId, String classId, String attendanceDate) {
        String id = UUID.randomUUID().toString();
        AttendanceRecord record = new AttendanceRecord(
                id, studentId, classId, attendanceDate,
                AttendanceRecord.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public AttendanceRecord markAbsent(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("attendance not found: " + id);
            }
            if (current.status() != AttendanceRecord.Status.REQUESTED
                    && current.status() != AttendanceRecord.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new AttendanceRecord(
                    current.id(), current.studentId(), current.classId(), current.attendanceDate(),
                    AttendanceRecord.Status.CONFIRMED, current.createdAt());
        });
    }

    public AttendanceRecord findById(String id) {
        AttendanceRecord record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("attendance not found: " + id);
        return record;
    }

    public List<AttendanceRecord> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
