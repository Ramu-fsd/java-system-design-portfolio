# Financial Services Architecture Principles

## 1. Establish authoritative systems
Identify the system of record for customer, account, payment, ledger, card, loan, investment and reference data. A service may own a bounded context without becoming the authoritative book of record for every related fact.

## 2. Protect financial invariants
- Use durable idempotency keys for externally retried commands.
- Post balanced debit/credit entries atomically within the ledger boundary.
- Treat posted ledger entries as immutable; correct with compensating entries.
- Separate authorization, clearing, settlement and accounting concepts.
- Reconcile internal records with external processors, schemes, banks and custodians.
- Do not infer transaction success solely from an HTTP timeout or client disconnect.

## 3. Select consistency deliberately
Strong consistency is needed for invariants such as available balance checks and ledger posting. Eventual consistency is often acceptable for notifications, analytics, search and customer-facing projections when staleness is visible and bounded.

## 4. Design trust boundaries
Distinguish customer authentication from service-to-service identity. Validate token issuer, audience, expiry, scopes and claims. Apply authorization at the owning service. Use mTLS/workload identity where supported; browsers generally use HTTPS and user tokens, not enterprise client certificates.

## 5. Engineer for failure
Use timeouts, bounded retries with jitter, circuit breakers, bulkheads, queues, outbox/CDC, idempotent consumers, reconciliation and tested recovery procedures. Retries must not create duplicate financial effects.

## 6. Treat compliance as architecture input
Map data classification, retention, consent, audit, access controls, residency, encryption, key management, operational resilience and third-party dependencies to applicable jurisdictional requirements. This guide does not assert compliance with any specific regulation.
