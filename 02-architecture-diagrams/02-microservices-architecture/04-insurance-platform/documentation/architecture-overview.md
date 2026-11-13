# Architecture Overview — Insurance Platform

## 1. Context

A platform for quote, underwriting, policy issuance, premium collection, claims and document handling.

The design uses independently deployable services aligned to business capabilities. Synchronous APIs are used for immediate decisions; events are used for asynchronous propagation and decoupling.

## 2. High-level interaction

1. Client traffic enters through an API Gateway / ingress boundary.
2. Authentication, coarse-grained rate limits and routing are applied at the edge.
3. The owning service validates business authorization and invariants.
4. A service accesses only its own persistence boundary.
5. Cross-service state propagation uses versioned events where asynchronous behavior is appropriate.
6. Metrics, logs and traces correlate the customer journey across services.

## 3. Critical workflow

A quote request obtains rating and underwriting decisions. Accepted quotes become policy applications. Policy issuance records coverage and emits PolicyIssued. Claims intake creates a case, validates policy coverage, obtains assessments and coordinates settlement. Long-running work is persisted as explicit case state.

## 4. Cross-cutting platform

- Java 21 and Spring Boot for service implementation.
- REST/JSON for synchronous APIs, with explicit timeout and error contracts.
- Kafka/Confluent for durable asynchronous event distribution where required.
- PostgreSQL as an illustrative service-owned database; Redis only for cache/short-lived state where justified.
- OpenShift on AWS (ROSA) as the container platform reference.
- OAuth2/OIDC, JWT validation, service-level authorization, workload identity and mTLS where appropriate.
- Micrometer, OpenTelemetry and centralized logs for operations.

## 5. Design constraints

- No direct database access across service boundaries.
- Avoid long synchronous call chains.
- Every critical command needs a retry/idempotency strategy.
- Event consumers must handle duplicate delivery.
- Apply bounded concurrency to protect databases and partner APIs.
- Model long-running business processes as durable state machines.
