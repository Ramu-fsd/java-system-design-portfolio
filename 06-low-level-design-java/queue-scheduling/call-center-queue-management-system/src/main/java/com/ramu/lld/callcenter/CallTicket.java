package com.ramu.lld.callcenter;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for call ticket.
 * State changes are performed by the domain service and represented by a new value.
 */
public record CallTicket(
        String id,
        String customerId,
        String skill,
        String agentId,
        Status status,
        Instant createdAt
) {
    public CallTicket {
        id = requireText(id, "id");
        customerId = requireText(customerId, "customerId");
        skill = requireText(skill, "skill");
        agentId = requireText(agentId, "agentId");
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
