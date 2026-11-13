package com.ramu.lld.voting;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Voting and polling management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class VotingService {
    private final Map<String, Ballot> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public VotingService() {
        this(Clock.systemUTC());
    }

    public VotingService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public Ballot castVote(
            String voterId, String electionId, String candidateId) {
        String id = UUID.randomUUID().toString();
        Ballot record = new Ballot(
                id, voterId, electionId, candidateId,
                Ballot.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public Ballot tallyVotes(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("vote not found: " + id);
            }
            if (current.status() != Ballot.Status.REQUESTED
                    && current.status() != Ballot.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new Ballot(
                    current.id(), current.voterId(), current.electionId(), current.candidateId(),
                    Ballot.Status.CONFIRMED, current.createdAt());
        });
    }

    public Ballot findById(String id) {
        Ballot record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("vote not found: " + id);
        return record;
    }

    public List<Ballot> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
