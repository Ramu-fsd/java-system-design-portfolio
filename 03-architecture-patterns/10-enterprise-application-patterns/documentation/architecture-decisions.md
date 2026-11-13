# ADR — Adopt Enterprise Application Patterns

- **Status:** Proposed reference decision
- **Context:** A banking domain starts as a modular monolith or a set of bounded contexts with explicit application, domain and infrastructure boundaries. Extract services only when independent deployment, scaling, ownership or fault isolation justifies the operational cost.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
