# Order fulfillment pipeline

A Java 21 low-level design exercise for a fulfillment order use case.

## Scope
- Create a fulfillment order request with validated identifiers and immutable state.
- Progress a request through a guarded lifecycle.
- Retrieve an individual record and list records in creation order.

## Design choices
- **Record-based domain model:** immutable snapshots and explicit invariants.
- **Application service:** owns use-case orchestration and state transitions.
- **ConcurrentHashMap:** thread-safe in-memory repository for this learning exercise.
- **Clock injection:** makes time-dependent behavior testable.
- **JUnit 5:** verifies the happy path and not-found behavior.

## Run
Requires JDK 21 and Maven 3.9+.

```bash
mvn clean test
mvn package
java -cp target/order-fulfillment-pipeline-flipkart-amazon-1.0.0.jar com.ramu.lld.orderfulfillment.OrderFulfillmentApplication
```

For a runnable classpath with Maven, use your IDE or:
```bash
mvn test
```

## Important production extensions
This is an executable LLD starter, not a production backend. Replace the in-memory repository with a database-backed repository; enforce state transitions and uniqueness in transactions; add authorization, audit events, idempotency keys, observability, and integration tests. For concurrent reservations or financial operations, use explicit locking/optimistic versioning and domain-specific consistency rules.
