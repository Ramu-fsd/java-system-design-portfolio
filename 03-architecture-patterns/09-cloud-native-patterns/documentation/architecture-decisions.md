# ADR — Adopt Cloud-Native Patterns

- **Status:** Proposed reference decision
- **Context:** Spring Boot services run on ROSA/OpenShift on AWS. Kubernetes readiness, liveness and startup probes have distinct purposes; HPA scales on meaningful signals while respecting database connection and Kafka partition limits. Deploy immutable images through a controlled CI/CD pipeline.
- **Decision:** Use the relevant pattern selectively where its stated problem exists, with explicit boundaries, failure behavior and operational ownership.
- **Alternatives:** Simpler synchronous/local design; managed platform capability; alternative pattern with lower operational complexity.
- **Consequences:** Improved separation or resilience may come with additional latency, distributed failure modes, governance and support effort.
- **Validation:** Prove with a representative workload, threat model, failure tests and operational readiness review.
