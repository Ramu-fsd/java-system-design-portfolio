# ADR — Adopt Distributed Systems Patterns

- **Status:** Proposed reference decision
- **Context:** A payment workflow must balance availability, consistency and partition tolerance. Keep the authoritative ledger strongly consistent within its transaction boundary; use events and read models for eventually consistent customer views. Avoid distributed locks when partitioning or single-writer ownership can solve the problem.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
