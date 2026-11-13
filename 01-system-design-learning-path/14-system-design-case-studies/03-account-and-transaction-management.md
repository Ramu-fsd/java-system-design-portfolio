# Case Study 03 — Account and Transaction Management

## 1. Problem statement

Design APIs and services for customer account details, account status, balances, and transaction history. The system may serve mobile banking, internet banking, contact-center tools, and authorized partner applications.

Clarify which platform owns customer identity, account master data, balances, and transaction records. This design assumes separate systems of record are integrated through domain services.

## 2. Functional requirements

- Retrieve accounts accessible to an authenticated customer.
- Retrieve account details and status.
- Retrieve balance with clear freshness semantics.
- Search and paginate transaction history.
- Apply account-level authorization and data masking.
- Maintain audit logs for sensitive access and changes.
- Support account status changes through authorized workflows.
- Provide consistent error contracts and traceability.

## 3. HLD

```mermaid
flowchart LR
    CLIENT[Mobile / Web / Contact Center] --> EDGE[WAF / API Gateway]
    EDGE --> IAM[Identity / Authorization]
    EDGE --> AGG[Account API / BFF]
    AGG --> AM[Account Domain Service]
    AGG --> BAL[Balance Adapter]
    AGG --> TXN[Transaction Query Service]
    AM --> ADB[(Account System of Record)]
    BAL --> CORE[Core Banking / Ledger]
    TXN --> READ[(Transaction Read Store)]
    CORE --> EVENTS[CDC / Domain Events]
    EVENTS --> READ
    AGG --> AUDIT[Audit Service]
    AGG --> OBS[Observability]
```

## 4. API sketch

- `GET /v1/customers/me/accounts`
- `GET /v1/accounts/{accountId}`
- `GET /v1/accounts/{accountId}/balance`
- `GET /v1/accounts/{accountId}/transactions?from=...&to=...&cursor=...`
- `POST /v1/accounts/{accountId}/status-change-requests` (if business workflow supports it)

Authorization must validate that the caller is entitled to access the requested account, not merely that the token is valid.

## 5. Transaction history design

Transaction history is often read-heavy. A query-optimized read store may be populated from core-banking events or controlled change-data-capture pipelines.

Define:
- Source of truth and projection ownership.
- Ordering and stable pagination.
- Late-arriving and corrected transactions.
- Reversal and pending transaction representation.
- Data freshness and reconciliation.
- Retention, archival, and privacy requirements.

Use cursor-based pagination for large histories. Offset pagination can become expensive and unstable as records are inserted.

## 6. Consistency decisions

- Account ownership and status checks may require authoritative reads for sensitive operations.
- Transaction history can often be eventually consistent if the product clearly communicates pending/freshness states.
- Balance display must define whether it is ledger, available, or intraday balance.
- Do not silently combine values from different sources without explaining timestamps and semantics.

## 7. Security and operations

- Enforce object-level authorization and field-level masking.
- Apply step-up authentication for sensitive actions where policy requires.
- Rate-limit expensive search and history endpoints.
- Audit sensitive data access and administrative changes.
- Monitor source-system latency, projection lag, stale balance responses, and authorization denials.
- Protect downstream core systems with bulkheads, timeouts, and bounded concurrency.

## 8. Failure scenarios

| Failure | Design response |
|---|---|
| Core banking unavailable | Apply approved degraded mode; do not invent a current balance |
| Read projection delayed | Expose freshness or pending state |
| User requests another customer's account | Deny through object-level authorization |
| Large history query | Enforce bounded date range and cursor pagination |
| CDC/event gap | Detect lag/gap and reconcile projection |
| Account status changes during request | Revalidate at the authoritative boundary for sensitive action |

## 9. Interview prompts

1. How would you design transaction history for millions of accounts?
2. When is eventual consistency acceptable for balances?
3. How do you prevent insecure direct object reference (IDOR)?
4. Why choose cursor pagination over offset pagination?
5. How do you detect and repair a stale read model?
