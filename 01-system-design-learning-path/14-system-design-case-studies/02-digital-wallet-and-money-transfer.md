# Case Study 02 — Digital Wallet and Money Transfer

## 1. Problem statement

Design a wallet platform that allows customers to view wallet balances, add funds through approved channels, transfer funds to another wallet, and review transaction history.

Clarify whether wallet balances represent stored value, a shadow balance backed by a bank account, or a ledger projection. This example assumes a regulated wallet with an authoritative double-entry ledger.

## 2. Functional requirements

- Create and manage wallet accounts.
- Perform customer identity and wallet eligibility checks.
- Show available and ledger balances.
- Add funds and withdraw through approved rails.
- Transfer between wallets.
- Place and release holds where required.
- Maintain transaction history and audit trail.
- Handle limits, fees, reversals, disputes, and reconciliation.

## 3. Core concepts

- **Ledger balance:** balance represented by posted accounting entries.
- **Available balance:** amount currently spendable after holds and applicable restrictions.
- **Hold:** reservation that reduces available funds without necessarily posting a final transfer.
- **Double-entry:** every accounting transaction has balanced debit and credit entries.
- **Idempotency:** repeated submission of the same logical operation must not create duplicate financial effects.

Never update a balance counter as the sole source of truth without a ledger and reconciliation model.

## 4. HLD

```mermaid
flowchart LR
    APP[Mobile / Web] --> API[API Gateway]
    API --> WALLET[Wallet Service]
    WALLET --> AUTH[Identity / Limits]
    WALLET --> DB[(Wallet Metadata)]
    WALLET --> LEDGER[Ledger Service]
    LEDGER --> LDB[(Double-entry Ledger)]
    WALLET --> K[Kafka / Outbox Events]
    K --> HIST[Transaction History Projection]
    K --> NOTIFY[Notification Service]
    WALLET --> RAIL[Funding / Withdrawal Adapter]
    RAIL --> BANK[Banking / Payment Rail]
    HIST --> HDB[(Read Store)]
```

## 5. Transfer flow

1. Authenticate and authorize the customer.
2. Validate wallet status, limits, currency, and beneficiary.
3. Create a transfer operation with an idempotency key.
4. Ledger validates available funds and posts balanced entries atomically within its consistency boundary.
5. Persist transfer outcome and publish a domain event.
6. Update transaction-history read model asynchronously.
7. Notify sender and recipient according to preferences.

If the ledger is a separate service, define the operation contract and recovery semantics carefully. Do not assume a distributed transaction across wallet and ledger databases.

## 6. API sketch

- `POST /v1/wallets/{walletId}/transfers`
- `GET /v1/wallets/{walletId}/balance`
- `GET /v1/wallets/{walletId}/transactions?cursor=...`
- `GET /v1/transfers/{transferId}`

Use idempotency for transfer creation. Protect wallet identifiers with object-level authorization; knowing a wallet ID must not grant access.

## 7. Data model sketch

- `Wallet(wallet_id, customer_ref, currency, status, created_at)`
- `Transfer(transfer_id, source_wallet, destination_wallet, amount, currency, status, idempotency_ref)`
- `LedgerTransaction(ledger_txn_id, business_ref, status, created_at)`
- `LedgerEntry(entry_id, ledger_txn_id, account_ref, direction, amount, currency)`
- `Hold(hold_id, wallet_id, amount, status, expiry_at)`

Ledger entries should be immutable or corrected through compensating/reversal entries under controlled accounting rules.

## 8. Consistency and concurrency

- Serialize or otherwise safely coordinate competing debits against the same wallet/account.
- Enforce available-balance rules in the authoritative ledger transaction.
- Use unique constraints for business operation/idempotency references.
- Avoid read-then-write balance checks in the API tier; concurrent requests can race.
- Treat read-model lag as an explicit product behavior.
- Expose timestamps or freshness metadata if transaction history is eventually consistent.

## 9. Reliability and security

- Use durable event publication and idempotent consumers.
- Bound retries and protect external funding rails.
- Apply transaction limits, velocity controls, and fraud detection.
- Encrypt sensitive data and restrict service identities.
- Audit balance-affecting operations.
- Reconcile funding/withdrawal records against external statements.

## 10. Failure scenarios

| Scenario | Handling |
|---|---|
| Same transfer submitted twice | Idempotency key returns the original logical transfer |
| Two concurrent debits | Ledger concurrency control prevents overspending |
| History projection delayed | Show processing/freshness state; ledger remains authoritative |
| Funding rail timeout | Unknown outcome; query/reconcile before resubmission |
| Notification provider unavailable | Retry asynchronously; do not reverse completed transfer |
| Event consumed twice | Idempotent projection update |

## 11. Interview prompts

1. How do you prevent wallet overdraft under concurrent requests?
2. Why is a double-entry ledger preferable to directly updating a balance?
3. How do holds affect available balance?
4. How do you handle eventual consistency in transaction history?
5. What is the correct behavior when a funding rail times out?
