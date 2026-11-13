# ADR — Adopt Event-Driven Patterns

- **Status:** Proposed reference decision
- **Context:** A payment service publishes PaymentInitiated and PaymentSettled events to Kafka. Partition by a stable business key when per-entity ordering matters. Use schema governance, bounded retries, DLQ ownership and replay procedures. Do not promise end-to-end exactly-once across a database and Kafka without a specific transaction design.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
