# Implementation roadmap and interview prompts — Hospital bed and ICU management

## Suggested evolution
1. Complete domain invariants and lifecycle state machine.
2. Introduce repository interface and a relational persistence adapter.
3. Add Spring Boot REST adapter, DTO validation and exception mapping.
4. Add authentication, authorization, audit and idempotency.
5. Add Kafka/outbox only where asynchronous integration is justified.
6. Add metrics, tracing, SLOs and operational runbooks.
7. Add load, soak, failure-injection and concurrency tests.

## Interview prompts
- What are the aggregate root and invariants?
- How do you prevent two requests from allocating the same resource?
- What happens when the client times out after the transaction commits?
- How do you guarantee event publication after a database commit?
- Which indexes would you add and how would you validate them?
- How would you scale reads without weakening critical write consistency?
- Which failures should be retried, and which should fail fast?
- What SLOs and alerts would you define?
