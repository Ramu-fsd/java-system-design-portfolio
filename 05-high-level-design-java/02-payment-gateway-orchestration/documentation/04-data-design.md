# Data Design — Payment Gateway Orchestration

## Core entities
Merchant, PaymentIntent, PaymentAttempt, ProcessorReference, TokenReference, WebhookDelivery, IdempotencyRecord

## Ownership and persistence
The service that owns a business invariant owns the authoritative write model. Avoid shared writable databases between independently deployable services.

## Data integrity
- Define keys, unique constraints and referential-integrity strategy.
- Use optimistic versioning or conditional writes for concurrent updates.
- Represent money with fixed precision or integer minor units and explicit currency.
- Retain audit history for security- and finance-sensitive changes.
- Define retention, archival, deletion and legal-hold requirements.

## Event envelope
Include event ID, type, schema version, aggregate ID/version, occurred-at timestamp, correlation ID and causation ID. Govern schema compatibility.

## Cache guidance
Cache derived/reference data with explicit TTL and invalidation. Never use Redis as the only source of truth for critical financial state.
