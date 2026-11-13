package com.ramu.lld.voting;

public final class VotingApplication {
    private VotingApplication() {}

    public static void main(String[] args) {
        var service = new VotingService();
        var created = service.castVote("sample-voterId", "sample-electionId", "sample-candidateId");
        System.out.println("Created: " + created);
        var progressed = service.tallyVotes(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total votes: " + service.findAll().size());
    }
}
