package com.ramu.lld.attendance;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for attendance record.
 * State changes are performed by the domain service and represented by a new value.
 */
public record AttendanceRecord(
        String id,
        String studentId,
        String classId,
        String attendanceDate,
        Status status,
        Instant createdAt
) {
    public AttendanceRecord {
        id = requireText(id, "id");
        studentId = requireText(studentId, "studentId");
        classId = requireText(classId, "classId");
        attendanceDate = requireText(attendanceDate, "attendanceDate");
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(createdAt, "createdAt");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }

    public enum Status {
        REQUESTED, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED
    }
}
