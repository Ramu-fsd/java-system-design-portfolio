package com.ramu.lld.voting;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VotingServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new VotingService();
        var created = service.castVote("test-voterId", "test-electionId", "test-candidateId");
        assertEquals(Ballot.Status.REQUESTED, created.status());
        var updated = service.tallyVotes(created.id());
        assertEquals(Ballot.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new VotingService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
