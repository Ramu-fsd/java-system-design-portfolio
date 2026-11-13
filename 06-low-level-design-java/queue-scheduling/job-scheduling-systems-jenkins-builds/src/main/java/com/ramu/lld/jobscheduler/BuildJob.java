package com.ramu.lld.jobscheduler;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for build job.
 * State changes are performed by the domain service and represented by a new value.
 */
public record BuildJob(
        String id,
        String repository,
        String branch,
        String agentId,
        Status status,
        Instant createdAt
) {
    public BuildJob {
        id = requireText(id, "id");
        repository = requireText(repository, "repository");
        branch = requireText(branch, "branch");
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
