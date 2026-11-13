# Digital Lending Platform

**Domain:** Consumer / SME lending

## Business context
Manage loan application intake, identity and document verification, eligibility, credit decisioning, offer generation, agreement, disbursement and repayment servicing.

## Main architecture components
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

## Key architecture focus
Keep model inputs, decision outcomes, policy versions and human overrides auditable. Separate application/origination workflow from the authoritative loan account and financial posting system.

## Diagrams
- `diagrams/high-level-architecture.drawio`
- `diagrams/component-and-integration-view.drawio`
- `mermaid/high-level-architecture.mmd`
- `mermaid/critical-business-flow.mmd`

## Documentation
- `architecture-overview.md`
- `domain-boundaries-and-data-ownership.md`
- `integration-and-api-event-contracts.md`
- `security-nfr-and-operations.md`
- `architecture-decisions.md`

## Starting partition / correlation key
applicationId for origination workflow; loanAccountId for servicing events

Reference design only. Validate details against the target institution's core systems, processor contracts, jurisdiction and control framework.
