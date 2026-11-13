# 08 — Distributed Transactions and Saga

This module explains how to coordinate business workflows across independently owned services without relying on one long-running distributed database transaction. Banking payment examples are used to explore Saga orchestration, choreography, compensating actions, idempotency, timeouts, and recovery.

## Learning objectives

- Understand why a local ACID transaction does not span independent services.
- Distinguish Saga orchestration from choreography.
- Model a long-running workflow as explicit states and transitions.
- Design compensating actions and understand their limitations.
- Handle retries, duplicate messages, timeouts, and unknown outcomes.
- Persist Saga progress and recover after process restarts.
- Operate and reconcile workflows that become stuck or partially complete.

## 1. Why distributed transactions are difficult

Consider a payment that involves:
- Payment service
- Account / ledger service
- Risk service
- External payment rail
- Notification service

Each service owns its own data store. A normal local database transaction cannot atomically commit changes across all those independent systems.

Two-phase commit (2PC) can coordinate certain transactional resources, but it introduces coupling and availability/operational constraints. It is often unsuitable across independently deployed services and external payment networks.

A Saga decomposes a business transaction into a sequence of local transactions. Each step commits locally and the workflow progresses through messages or commands.

## 2. Saga model

A Saga consists of:
- Local transaction steps.
- A durable record of workflow progress.
- Retry and timeout rules.
- Compensating actions for steps that need reversal.
- A terminal success, rejection, or manual-recovery outcome.

Illustrative payment workflow:

| Step | Forward action | Possible compensation |
|---|---|---|
| 1 | Create payment instruction | Cancel instruction if still cancellable |
| 2 | Place funds hold | Release hold |
| 3 | Perform risk assessment | Usually no financial compensation; record decision |
| 4 | Submit to external rail | Depends on rail; cancellation/recall may be a separate process |
| 5 | Receive settlement result | Reversal or adjustment only under approved business rules |

A compensation is not necessarily a literal rollback. Once an external payment has been submitted or settled, the action may be irreversible. A new business operation—such as a recall, refund, or adjustment—may be required.

## 3. Orchestration vs choreography

### Orchestration

A central Saga orchestrator stores workflow state and issues commands to participants.

Advantages:
- Workflow is explicit and centrally visible.
- Easier to understand complex branching and timeout behavior.
- Central place for recovery and operational status.

Trade-offs:
- Orchestrator can become overly complex.
- It must be highly available and durable.
- Participants must still be idempotent.

### Choreography

Services react to events and publish subsequent events without a central coordinator.

Advantages:
- Less centralized workflow control.
- Participants can evolve independently when contracts are well governed.

Trade-offs:
- End-to-end flow can become difficult to understand.
- Cyclic event dependencies and hidden coupling can emerge.
- Global timeout, recovery, and audit visibility are harder.

| Consideration | Orchestration | Choreography |
|---|---|---|
| Workflow visibility | Centralized | Distributed |
| Control flow | Explicit commands | Event reactions |
| Complex branching | Often easier | Can become difficult |
| Coupling | Orchestrator knows participants | Participants know event contracts |
| Recovery operations | Central workflow state | Requires distributed correlation/monitoring |
| Suitable use | Complex long-running processes | Simpler event reactions |

Choose based on workflow complexity, ownership, and operational requirements—not fashion.

## 4. Payment Saga state machine

Example states:

```text
RECEIVED
   |
   v
VALIDATING
   |-----------------------> REJECTED
   v
FUNDS_HELD
   |
   v
RISK_APPROVED
   |-----------------------> HOLD_RELEASE_PENDING
   v
SUBMISSION_PENDING
   |
   v
SUBMITTED
   |-----------------------> RECALL_OR_MANUAL_REVIEW
   v
SETTLEMENT_PENDING
   |-----------------------> FAILED_OR_RECONCILIATION
   v
SETTLED
```

The state model must reflect the actual payment rail and domain. Do not use `FAILED` to mean every unknown or delayed outcome. A timeout after submission may mean the external system processed the payment but the response was lost.

Define:
- Allowed transitions.
- Terminal states.
- Retryable states.
- Compensation states.
- Manual-review states.
- Version/sequence rules to reject stale transitions.

## 5. Example orchestration flow

1. Client sends payment command with an idempotency key.
2. Payment service persists the payment and starts a Saga.
3. Orchestrator requests a funds hold.
4. Account/ledger service places the hold and replies with a stable result.
5. Orchestrator requests risk evaluation.
6. If risk rejects, orchestrator requests hold release.
7. If risk approves, orchestrator submits to the payment rail.
8. Rail response or later status event advances the workflow.
9. Settlement confirmation marks the payment settled.
10. Notification is emitted after the appropriate business state transition.

Keep local database transactions short. Do not hold a transaction open while waiting for another service or external rail.

## 6. Compensation design

For every forward action, ask:
- Is the action reversible?
- Is reversal immediate or asynchronous?
- Can the action already have crossed an external boundary?
- Does compensation itself need retries and idempotency?
- What happens if compensation fails?
- Is manual intervention required?
- What audit evidence is needed?

Examples:
- Release a funds hold after a pre-submission rejection.
- Cancel an internal reservation if the downstream operation never started.
- Initiate a refund or recall after a completed external movement, subject to business and rail rules.

Compensation should be a domain operation with its own identity and audit record. Do not delete historical facts to simulate rollback.

## 7. Timeouts and unknown outcomes

A timeout means the caller did not receive a response within the allowed time. It does not prove that the remote action failed.

Example:
- Payment service submits a transfer to a rail.
- Rail processes it.
- Network response is lost.
- Payment service times out.

Safe response:
1. Mark the outcome as unknown/pending reconciliation, not definitively failed.
2. Query the rail using its stable reference if supported.
3. Consume status notifications where available.
4. Retry only with a rail-supported idempotency/reference strategy.
5. Reconcile before creating a new financial instruction.
6. Escalate to manual investigation after defined thresholds.

Blindly resubmitting can create duplicate payments.

## 8. Idempotency and message handling

Every command and participant operation should define:
- Stable command/Saga/step identifiers.
- Duplicate detection scope and retention.
- Behavior for concurrent duplicate commands.
- Durable result storage.
- Retry classification and backoff.
- Stale/out-of-order message handling.

A participant should be able to receive the same command more than once without repeating the business effect. Use unique constraints and durable state transitions, not only in-memory flags.

## 9. Durable Saga state and recovery

Persist at least:
- Saga ID and business reference.
- Current state and state version.
- Step and participant identifiers.
- Command/event IDs and correlation metadata.
- Attempt count and next retry time.
- Deadlines and timeout status.
- Compensation progress.
- Last failure classification and safe diagnostic details.
- Audit timestamps.

Recovery process:
1. Find non-terminal Sagas past their expected step deadline.
2. Determine whether the last command was sent and whether a result was recorded.
3. Query participant state or external system before repeating side effects.
4. Resume, compensate, reconcile, or route to manual review.
5. Record operator actions with identity and reason.

Do not rely on a process-local timer or memory as the only record of workflow progress.

## 10. Operational controls

Monitor:
- Active Sagas by state and age.
- Oldest pending workflow.
- Step latency and timeout rate.
- Retry and compensation attempts.
- Failed compensations.
- Unknown external outcomes.
- Manual-review queue size and age.
- End-to-end completion and rejection rates.

Define alerts and operational runbooks for stuck workflows. Provide authorized, audited tooling to inspect and safely resume or resolve a Saga.

## 11. Common Saga anti-patterns

- Treating compensation as a guaranteed database rollback.
- Assuming a timeout means the remote operation failed.
- Retrying an external payment without idempotency/reconciliation.
- Keeping Saga state only in memory.
- Creating a generic orchestrator with no business ownership.
- Publishing events without durable state transition tracking.
- No timeout policy or stuck-workflow alert.
- Allowing stale messages to overwrite newer state.
- No audit trail for compensation or manual intervention.

## 12. Architect-level interview questions

1. Why is a Saga useful in microservices?
2. Compare orchestration and choreography.
3. What is a compensating transaction? Is it always a rollback?
4. How do you handle a payment timeout after external submission?
5. How do you prevent duplicate execution of a Saga step?
6. What information should be persisted in Saga state?
7. How do you recover a Saga after an orchestrator restart?
8. What if a compensation action fails?
9. How do you handle out-of-order events?
10. When would you choose manual reconciliation instead of automatic retry?
11. Why is 2PC often avoided across microservices?
12. How do you make Saga operations observable and auditable?

## Suggested hands-on deliverables

- `payment-saga-state-machine.md`
- `orchestration-vs-choreography.md`
- `compensation-and-recovery-matrix.md`
- `saga-persistence-model.md`
- `stuck-saga-operations-runbook.md`
- `saga-review-checklist.md`

## Next module

`09-resilience-and-fault-tolerance` — timeouts, retries, circuit breakers, bulkheads, rate limiting, graceful degradation, and failure testing.
