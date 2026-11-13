# ADR — Adopt Security Patterns

- **Status:** Proposed reference decision
- **Context:** A browser authenticates using OIDC and sends an access token over HTTPS. Managed service-to-service calls can use mTLS with workload certificates. Vault or an approved secrets platform manages secrets and PKI lifecycle. Public browsers generally should not be expected to present enterprise client certificates.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
