# Banking and Fintech NFR Reference

Critical invariants:
- A transfer must not debit twice because of client retry or timeout.
- An accepted transaction must be traceable through authorization, posting, settlement, and reconciliation states.
- A notification failure must not reverse a successfully committed ledger transaction.
- A delayed processor response must result in a queryable pending/unknown state, not an assumed failure or success.

Requirement areas include transaction integrity, idempotency, auditability, peak capacity, reconciliation/replay, data classification, and business-approved RTO/RPO. Targets depend on business criticality and risk appetite.
