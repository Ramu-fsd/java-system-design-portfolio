# Architecture Overview — Travel Booking Platform

## 1. Context

A travel platform coordinating search, availability, time-limited reservations, payment and supplier confirmation.

The design uses independently deployable services aligned to business capabilities. Synchronous APIs are used for immediate decisions; events are used for asynchronous propagation and decoupling.

## 2. High-level interaction

1. Client traffic enters through an API Gateway / ingress boundary.
2. Authentication, coarse-grained rate limits and routing are applied at the edge.
3. The owning service validates business authorization and invariants.
4. A service accesses only its own persistence boundary.
5. Cross-service state propagation uses versioned events where asynchronous behavior is appropriate.
6. Metrics, logs and traces correlate the customer journey across services.

## 3. Critical workflow

Search returns indicative availability. Booking requests a time-bound hold from the supplier/inventory boundary. Payment is authorized within the hold window. Supplier confirmation converts the hold to a booking. If confirmation fails or the hold expires, payment is voided/refunded according to provider capabilities and the booking enters a visible exception state.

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
