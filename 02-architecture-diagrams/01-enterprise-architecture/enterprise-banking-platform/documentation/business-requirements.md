# Business Requirements

## Business objective

Provide a secure digital channel for retail and business customers to view accounts, onboard, initiate transfers and receive transaction notifications.

## Personas

- Retail banking customer
- Business banking operator with delegated permissions
- Customer support / operations user
- Compliance and audit analyst
- Platform operations engineer

## In-scope capabilities

1. Customer onboarding and KYC status tracking.
2. Account summary and transaction history.
3. Internal account-to-account transfer initiation.
4. Transfer status inquiry.
5. Notifications for accepted, posted, rejected or reversed transactions.
6. Auditable administrative and support operations.

## Out of scope for this reference case study

- Detailed card authorization and settlement.
- External payment-rail certification.
- Full AML model implementation.
- Real customer data or production credentials.
- A jurisdiction-specific regulatory interpretation.

## Business invariants

- A transfer must not debit funds without a corresponding credit or an explicitly modeled clearing/suspense entry.
- A client retry must not create a duplicate transfer.
- A transaction reference must support end-to-end investigation.
- A posted ledger entry is immutable; correction is performed through compensating entries, not destructive updates.
- Authorization must be checked for every account and operation, not inferred solely from a valid login.
