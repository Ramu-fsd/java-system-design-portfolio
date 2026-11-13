# Case Study 01 — Banking Payment Processing System

## 1. Problem statement and scope

Design a payment platform that accepts a customer payment instruction, validates and authorizes it, records the payment intent, posts ledger entries, submits to an external payment rail, tracks settlement, and notifies the customer.

Clarify whether the platform owns the ledger, connects to an existing ledger, or only orchestrates payment instructions. This design assumes a payment orchestration service integrates with a separate authoritative ledger and external rail.

## 2. Functional requirements

- Accept payment instructions from web/mobile/API clients.
- Authenticate the caller and authorize the requested action.
- Validate account status, limits, currency, and payment details.
- Prevent duplicate processing using an idempotency key.
- Persist payment state and publish processing events.
- Coordinate risk checks and ledger posting.
- Submit to external payment rail and track status.
- Support status inquiry, cancellation where permitted, and reconciliation.
- Notify customers of meaningful state changes.
- Maintain immutable audit evidence for critical actions.

## 3. Illustrative NFRs

| Dimension | Example target / design question |
|---|---|
| API availability | Define target for payment acceptance separately from settlement |
| API latency | Define p95/p99 for synchronous validation and acceptance |
| Throughput | Estimate average, peak, and burst TPS |
| Durability | Accepted instruction must be durably recorded before acknowledging acceptance |
| Consistency | Strong consistency for ledger posting and idempotency ownership |
| Recovery | Define RTO/RPO by business capability |
| Security | TLS/mTLS where appropriate, OAuth2/OIDC, least privilege, encryption and audit |
| Observability | Trace payment journey; alert on stuck state, age, lag and reconciliation breaks |

Targets must be agreed with business and operations; do not use these illustrative categories as contractual commitments.

## 4. High-level architecture

```mermaid
flowchart LR
    C[Mobile / Web / Partner] --> EDGE[WAF / API Gateway]
    EDGE --> PS[Payment Service]
    PS --> RISK[Risk / Fraud Service]
    PS --> DB[(Payment DB)]
    PS --> OUTBOX[Transactional Outbox]
    OUTBOX --> K[Kafka]
    K --> LP[Ledger Adapter]
    LP --> LEDGER[(Authoritative Ledger)]
    K --> RAIL[Rail Connector]
    RAIL --> EXT[External Payment Rail]
    EXT --> SETTLE[Settlement / Reconciliation]
    K --> NOTIFY[Notification Service]
    PS --> OBS[Logs / Metrics / Traces]
    LP --> OBS
    RAIL --> OBS
```

This is a logical architecture. The exact event choreography, database boundaries, and ledger integration depend on the existing enterprise platform.

## 5. Core payment lifecycle

Example states:

`RECEIVED → VALIDATING → ACCEPTED → PROCESSING → LEDGER_POSTED → SUBMITTED → SETTLED`

Alternative terminal or intermediate states may include `REJECTED`, `FAILED`, `PENDING_EXTERNAL`, `RETURNED`, `CANCELLED`, and `RECONCILIATION_REQUIRED`.

Do not collapse all outcomes into `SUCCESS` or `FAILED`. An external timeout can mean the rail accepted the instruction but the response was lost.

## 6. API sketch

### Create payment

`POST /v1/payments`

Headers:
- `Authorization: Bearer <token>`
- `Idempotency-Key: <opaque-client-key>`
- `X-Correlation-Id: <opaque-correlation-id>` (if required by enterprise standard)

Example request:

```json
{
  "sourceAccountId": "opaque-account-ref",
  "beneficiaryId": "opaque-beneficiary-ref",
  "amount": {
    "value": "1250.00",
    "currency": "INR"
  },
  "paymentRail": "INSTANT"
}
```

Illustrative response:

```json
{
  "paymentId": "pay_opaque_id",
  "status": "ACCEPTED",
  "statusUrl": "/v1/payments/pay_opaque_id"
}
```

`202 Accepted` means the instruction has been accepted for processing, not necessarily settled. Define the exact contract and durability guarantee.

### Query payment

`GET /v1/payments/{paymentId}`

Return current state, timestamps, and permitted customer-facing reason codes. Do not expose internal fraud rules or sensitive operational details.

## 7. Data ownership and persistence

- Payment service owns payment instruction and workflow state.
- Ledger owns authoritative balances and accounting entries.
- Rail connector owns transport/submission metadata, not the authoritative ledger.
- Reconciliation service owns comparison results and exception cases.
- Notification service owns delivery attempts and provider responses.

Use database constraints to enforce idempotency scope. Persist the idempotency key, request fingerprint, and resulting payment reference according to retention and privacy policy. Reusing a key with a different payload should be rejected.

## 8. Reliability and consistency

- Use a local database transaction to persist payment state and an outbox record atomically.
- Publish outbox records asynchronously and make publication retryable.
- Consumers must be idempotent.
- Use a stable business operation ID across retries and event replay.
- Apply explicit timeouts and bounded retries with backoff and jitter.
- Use status inquiry and reconciliation for unknown external outcomes.
- Avoid distributed database transactions across payment, ledger, and rail.
- Use Saga/workflow state where multiple independently owned services participate.

## 9. Security and compliance

- Authenticate clients and authorize account-level actions.
- Enforce maker-checker or additional approval rules where business policy requires.
- Protect sensitive payment data in transit and at rest.
- Keep secrets in an approved secret manager.
- Use service identities and least-privilege access.
- Separate audit records from diagnostic logs.
- Mask or omit credentials, card data, and unnecessary PII.
- Apply velocity/amount limits and fraud controls.

## 10. Failure scenarios

| Failure | Expected design response |
|---|---|
| Client retries after timeout | Return same logical result for same idempotency key |
| Payment DB commits but event publish fails | Outbox publisher retries |
| Consumer processes event twice | Idempotent consumer and unique business operation constraint |
| Ledger request times out | Query ledger by operation reference; do not blindly post again |
| External rail response is lost | Mark outcome unknown/pending; status inquiry and reconciliation |
| Kafka lag grows | Alert on lag and event age; scale only within downstream limits |
| Region fails | Invoke approved DR plan; restore single writer and reconcile in-flight payments |

## 11. Scaling and operations

- Scale stateless API and adapter services horizontally.
- Partition Kafka by a key that supports required ordering; choose key carefully to avoid hot partitions.
- Protect ledger connection capacity and account-level concurrency.
- Track acceptance rate, payment age by state, ledger posting latency, rail response, settlement completion, Kafka lag, and reconciliation breaks.
- Use multi-AZ deployment and tested database recovery.
- Define separate SLOs for acceptance, processing completion, and settlement.

## 12. Trade-offs to discuss

- Synchronous versus asynchronous validation.
- Choreography versus orchestration.
- Relational database versus event store for workflow state.
- Kafka partition key and ordering scope.
- Centralized versus domain-owned ledger integration.
- Active-passive versus active-active processing and write ownership.

## 13. Interview prompts

1. How do you guarantee that a payment is not posted twice?
2. What does `202 Accepted` mean in this architecture?
3. How do you handle an external rail timeout?
4. Why use the transactional outbox?
5. How would you reconcile a payment that is marked submitted but has no settlement confirmation?
