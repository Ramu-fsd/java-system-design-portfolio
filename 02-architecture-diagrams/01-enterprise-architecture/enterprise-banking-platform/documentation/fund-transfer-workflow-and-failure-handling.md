# Fund Transfer – Detailed Workflow and Failure Handling

## 1. Scope

This document describes an illustrative internal account-to-account transfer. External payment rails, settlement finality, clearing windows and scheme-specific rules are outside this workflow and require separate designs.

## 2. Request contract

`POST /api/v1/transfers`

Example request:

```json
{
  "sourceAccountId": "ACC-10001",
  "destinationAccountId": "ACC-20002",
  "amount": "1250.00",
  "currency": "INR",
  "reference": "RENT-NOV"
}
```

Required headers:
- `Authorization: Bearer <access-token>`
- `Idempotency-Key: <unique-client-generated-value>`
- `X-Correlation-ID: <request-correlation-id>` (or use trace context)

Use a decimal representation with explicit currency and scale rules. Never use binary floating point for money.

## 3. Processing stages

1. **Authenticate:** gateway validates token signature, issuer, audience, expiry and required scopes. The service still performs business authorization.
2. **Idempotency lookup:** Payment Service checks a key scoped to the authenticated customer and operation. Persist a request hash so reusing the same key with a different payload is rejected.
3. **Create workflow record:** store transfer ID and state such as `RECEIVED` / `VALIDATING`.
4. **Validate:** verify account ownership, status, restrictions, currency, limits, amount, fraud/risk decisions and available balance according to authoritative rules.
5. **Post ledger:** Ledger Service executes debit and credit entries atomically. It must enforce balance and concurrency rules within the authoritative ledger transaction.
6. **Persist outbox:** write the domain event to an outbox table in the same database transaction as the ledger posting.
7. **Respond:** return a documented state. Use `202 Accepted` when processing remains asynchronous; use a completed response only when the posting is confirmed.
8. **Publish event:** an outbox relay publishes the event to Kafka and records publication progress.
9. **Consume:** downstream consumers deduplicate by stable event ID and apply side effects transactionally.
10. **Notify and reconcile:** notifications are not proof of settlement. Reconciliation checks internal and external records where applicable.

## 4. Ledger transaction invariants

For a simple internal transfer in one currency:

- Debit the source account by amount.
- Credit the destination account by the same amount.
- Total debits equal total credits for the journal.
- Both entries commit or neither commits.
- Each transfer reference is unique for the posting operation.
- Posted journal entries are immutable; corrections use compensating entries.

A simplified conceptual transaction:

```sql
BEGIN;

-- Lock or otherwise serialize updates for the affected accounts
-- in a deterministic order to reduce deadlock risk.

INSERT INTO journal_entry (..., transfer_id, account_id, entry_type, amount, currency)
VALUES
  (..., :transfer_id, :source_account, 'DEBIT',  :amount, :currency),
  (..., :transfer_id, :destination_account, 'CREDIT', :amount, :currency);

INSERT INTO outbox_event (event_id, aggregate_id, event_type, payload, status)
VALUES (:event_id, :transfer_id, 'TransferPosted', :payload, 'NEW');

COMMIT;
```

This is illustrative SQL, not a complete ledger implementation. Real designs need chart-of-accounts rules, currency precision, holds, available vs ledger balance, concurrency control, unique constraints, audit, reversal semantics and reconciliation.

## 5. Idempotency design

- Scope key by customer/tenant + operation.
- Store key, canonical request hash, transfer ID, state, response reference and expiry policy.
- Same key + same payload: return the original transfer result or current status.
- Same key + different payload: reject with a conflict response.
- Enforce uniqueness in the database; do not rely on an in-memory cache.
- A timeout after ledger commit must be resolved by querying the same transfer ID/key, not by creating a new transfer.

## 6. Outbox and Kafka delivery

The transactional outbox addresses the dual-write problem between the ledger database and Kafka. It does **not** make the database and Kafka one distributed ACID transaction.

Expected behavior:
- The outbox row commits with the ledger entries.
- Relay publishes the event with a stable `eventId`.
- If Kafka accepts the event but the relay crashes before marking it published, the event can be published again.
- Consumers therefore must be idempotent.
- Consumer side effect and processed-event marker should commit atomically in the consumer's database.
- Configure retry topics or bounded retry policies and dead-letter handling; alert and provide controlled replay procedures.

Kafka producer idempotence helps with producer retry duplication within its guarantees, but it does not eliminate application-level duplicates across relay restarts or consumer redelivery.

## 7. Failure scenarios

| Failure | Expected handling |
|---|---|
| Invalid / expired token | Reject before business processing |
| Same idempotency key repeated | Return existing result; do not post again |
| Same key with different payload | Reject as conflict |
| Account validation unavailable | Fail closed or return retryable pending/error according to risk policy; do not post |
| Ledger DB transaction rolls back | No journal or outbox row is committed |
| Ledger commit succeeds but response is lost | Resolve using transfer ID/idempotency record; never blindly post again |
| Kafka unavailable | Keep committed outbox row; retry publication with backoff |
| Relay publishes but loses ACK | Possible duplicate event; stable event ID and idempotent consumer |
| Consumer crashes before DB commit | Kafka redelivery; no committed side effect |
| Consumer commits DB but crashes before offset commit | Redelivery; deduplication prevents duplicate side effect |
| Notification provider unavailable | Retry independently; transfer posting remains valid |
| Reconciliation mismatch | Quarantine / investigate with controlled compensating workflow; never silently edit posted ledger rows |

## 8. Compensation and reversal

A timeout or downstream notification failure is not a reason to reverse a successfully posted transfer. Compensation is a new business transaction with its own authorization, reason, audit trail and linked original transfer. Reversal rules depend on whether funds are still internal, reserved, settled or sent to an external rail.

## 9. Observability

Propagate trace context and correlation ID across HTTP and Kafka headers. Record transfer ID and event ID in structured logs, subject to data masking. Monitor:
- transfer success, rejection and failure rates;
- ledger posting latency and DB lock waits;
- idempotency conflict / replay counts;
- outbox oldest-record age and backlog;
- Kafka publish errors and consumer lag;
- duplicate event detection and DLQ depth;
- notification delivery latency.

## 10. Interview discussion points

Be prepared to explain:
1. Why the ledger write is one ACID transaction.
2. Why Payment Service does not update ledger tables directly.
3. Why an outbox is safer than DB commit followed by a Kafka publish.
4. Why at-least-once delivery plus idempotent consumers is a practical design.
5. Why a timeout does not prove a transfer failed.
6. Why notifications and read models can be eventually consistent while the ledger remains authoritative.
