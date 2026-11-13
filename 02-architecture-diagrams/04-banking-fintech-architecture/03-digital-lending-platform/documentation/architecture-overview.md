# Digital Lending Platform — Architecture Overview

## Business context
Manage loan application intake, identity and document verification, eligibility, credit decisioning, offer generation, agreement, disbursement and repayment servicing.

## Logical components
- **Applicant / Partner Portal** — capability / integration / platform boundary.
- **Loan Application API** — capability / integration / platform boundary.
- **KYC / Document Verification** — capability / integration / platform boundary.
- **Credit Bureau / Data Partners** — capability / integration / platform boundary.
- **Underwriting & Decision Engine** — capability / integration / platform boundary.
- **Loan Origination Service** — capability / integration / platform boundary.
- **Core Loan / Ledger System** — capability / integration / platform boundary.
- **Kafka Workflow Events** — capability / integration / platform boundary.
- **Application & Decision Store** — authoritative or domain-owned persistence.
- **Decision Audit / Reporting** — capability / integration / platform boundary.

## End-to-end flow
1. A customer, merchant, advisor, partner or external financial network initiates a request.
2. The edge layer applies network protections, request validation and identity-token checks.
3. The owning domain service authenticates the caller's permissions and validates business rules.
4. The service persists its own workflow state and an outbox record when publishing an event.
5. Domain services call authoritative systems for decisions or financial posting where required.
6. Events drive independent downstream projections, notifications, audit and reporting.
7. Reconciliation resolves differences between internal state and external systems of record.

## Domain-specific architectural focus
Keep model inputs, decision outcomes, policy versions and human overrides auditable. Separate application/origination workflow from the authoritative loan account and financial posting system.

## Consistency model
Use strong consistency inside the transaction boundary that protects a financial invariant. Use asynchronous events for downstream propagation and projections, with explicit freshness indicators and reconciliation.
