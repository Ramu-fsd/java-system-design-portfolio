package com.ramu.lld.jobscheduler;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Build job scheduling.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class BuildJobScheduler {
    private final Map<String, BuildJob> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public BuildJobScheduler() {
        this(Clock.systemUTC());
    }

    public BuildJobScheduler(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public BuildJob scheduleBuild(
            String repository, String branch, String agentId) {
        String id = UUID.randomUUID().toString();
        BuildJob record = new BuildJob(
                id, repository, branch, agentId,
                BuildJob.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public BuildJob startBuild(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("job not found: " + id);
            }
            if (current.status() != BuildJob.Status.REQUESTED
                    && current.status() != BuildJob.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new BuildJob(
                    current.id(), current.repository(), current.branch(), current.agentId(),
                    BuildJob.Status.CONFIRMED, current.createdAt());
        });
    }

    public BuildJob findById(String id) {
        BuildJob record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("job not found: " + id);
        return record;
    }

    public List<BuildJob> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
