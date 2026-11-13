# ADR — Adopt API Design Patterns

- **Status:** Proposed reference decision
- **Context:** A transfer API accepts an idempotency key and client request identifier. It validates authorization and business constraints, returns a stable operation resource, and supports pagination for transaction history. Version contracts deliberately and publish deprecation windows.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
