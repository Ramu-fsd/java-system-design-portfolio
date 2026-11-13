# Distributed System Patterns: Architecture Overview

## Context
Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics.

## Intent
Apply the patterns in this category to isolate decisions, clarify responsibilities and make change safer.

## Pattern inventory
Saga, Transactional Outbox, CQRS, Event Sourcing, Idempotent Consumer, Circuit Breaker, Bulkhead, Retry with Backoff, Leader Election, Distributed Lock.

## Design guidance
Assume at-least-once delivery. Make consumers idempotent, use an outbox/CDC for reliable publication, define saga compensation, and set retry budgets. Avoid claiming end-to-end exactly-once across independent systems.

## Quality attributes
- **Maintainability:** cohesive responsibilities and explicit contracts.
- **Testability:** isolate collaborators behind stable interfaces.
- **Reliability:** define failure behavior and safe defaults.
- **Security:** validate inputs, authorize operations and protect sensitive data.
- **Observability:** log decisions with correlation identifiers; expose metrics and traces.

## Review questions
- What problem does the pattern solve?
- Which simpler alternative was considered?
- What new coupling, runtime cost or operational burden does it introduce?
- How will it be tested under failure and load?
