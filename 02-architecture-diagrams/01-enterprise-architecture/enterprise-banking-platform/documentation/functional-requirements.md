# Functional Requirements

| ID | Requirement | Expected behavior |
|---|---|---|
| FR-01 | Customer onboarding | Capture customer details and maintain a traceable onboarding state machine |
| FR-02 | KYC integration | Submit evidence references to approved KYC providers and record decisions |
| FR-03 | Account inquiry | Return authorized account summaries and account status |
| FR-04 | Transfer initiation | Validate source, destination, amount, currency, limits and available status |
| FR-05 | Idempotency | Enforce a client-supplied idempotency key scoped to customer / operation |
| FR-06 | Ledger posting | Record balanced debit and credit entries atomically |
| FR-07 | Transfer status | Expose lifecycle states and a stable transaction reference |
| FR-08 | Notifications | Publish transaction events and dispatch customer notifications |
| FR-09 | Audit | Record actor, action, timestamp, correlation ID and outcome |
| FR-10 | Reconciliation | Support comparison of internal postings with external/core-system records |

## Suggested transfer state model

`RECEIVED -> VALIDATING -> ACCEPTED -> POSTED`

Alternative terminal states include `REJECTED`, `FAILED` and `REVERSED`. State transitions must be explicit, persisted and auditable. The API contract must distinguish request acceptance from final posting.

## API examples

- `POST /api/v1/transfers` — create transfer; require an idempotency key.
- `GET /api/v1/transfers/{transferId}` — retrieve transfer status.
- `GET /api/v1/accounts/{accountId}/summary` — retrieve authorized account summary.
- `GET /api/v1/accounts/{accountId}/transactions` — retrieve paginated transaction history.

Use versioned contracts, schema validation, pagination limits and consistent error responses.
