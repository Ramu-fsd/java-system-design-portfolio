# ADR — Adopt Resilience Patterns

- **Status:** Proposed reference decision
- **Context:** A payment orchestration service calls external payment rails. Bound every call with timeouts, retry only transient failures and only when the operation is safe, isolate provider pools with bulkheads, and open a circuit when a dependency is unhealthy. Do not use a fallback that fabricates a successful payment result.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
