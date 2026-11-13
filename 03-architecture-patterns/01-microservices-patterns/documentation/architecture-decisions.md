# ADR — Adopt Microservices Patterns

- **Status:** Proposed reference decision
- **Context:** A digital banking platform decomposes customer, account, payment and notification capabilities into independently owned services. Each service owns its data and exposes APIs or events. Use an API gateway for north-south policy enforcement, BFF only when channels need distinct aggregation, and Saga for cross-service workflows.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
