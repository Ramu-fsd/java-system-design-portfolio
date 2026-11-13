package com.ramu.lld.seatallocation;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for exam seat allocation.
 * State changes are performed by the domain service and represented by a new value.
 */
public record ExamSeatAllocation(
        String id,
        String studentId,
        String examId,
        String seatId,
        Status status,
        Instant createdAt
) {
    public ExamSeatAllocation {
        id = requireText(id, "id");
        studentId = requireText(studentId, "studentId");
        examId = requireText(examId, "examId");
        seatId = requireText(seatId, "seatId");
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
