# ADR — Adopt Integration Patterns

- **Status:** Proposed reference decision
- **Context:** A bank integrates with legacy mainframe services and external payment networks. Adapters isolate protocol differences; an anti-corruption layer protects domain models; translators map external messages into canonical internal contracts. Keep the canonical model purposeful rather than forcing every domain into one giant schema.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
