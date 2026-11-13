package com.ramu.lld.voting;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for ballot.
 * State changes are performed by the domain service and represented by a new value.
 */
public record Ballot(
        String id,
        String voterId,
        String electionId,
        String candidateId,
        Status status,
        Instant createdAt
) {
    public Ballot {
        id = requireText(id, "id");
        voterId = requireText(voterId, "voterId");
        electionId = requireText(electionId, "electionId");
        candidateId = requireText(candidateId, "candidateId");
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
