# Low-Level Design — Payment Gateway Orchestration

## Core domain objects
Merchant, PaymentIntent, PaymentAttempt, ProcessorReference, TokenReference, WebhookDelivery, IdempotencyRecord

## Suggested package structure
```text
com.example.application
├── api                 # REST controllers and request/response DTOs
├── application         # use cases and orchestration
├── domain              # aggregates, value objects and policies
├── infrastructure      # persistence, Kafka and external adapters
├── security            # authorization and identity integration
└── observability       # metrics, tracing and audit support
```

## Responsibilities
- Controller: transport validation and HTTP mapping only.
- Application service: use-case orchestration and transaction boundary.
- Domain model: enforce business invariants.
- Repository: persistence contract.
- Infrastructure adapter: database, Kafka or external provider implementation.
- Event handler: idempotent asynchronous processing.

## Concurrency and consistency
Use optimistic locking or conditional writes for contested state. Define transaction scope explicitly. A database transaction does not span Kafka or external providers.

## Error model
Return stable problem details with correlation ID. Distinguish validation, authorization, conflict, dependency timeout and retryable failures.
