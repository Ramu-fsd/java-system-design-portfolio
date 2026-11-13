# Insurance Claims Lifecycle Events

**Domain:** Insurance

## Business problem
Coordinate claim intake, policy validation, document processing, fraud scoring, assessment, approval, settlement, and customer updates.

## Architecture at a glance
See `diagrams/high-level-architecture.drawio`, `diagrams/event-flow.drawio`, and `mermaid/high-level-architecture.mmd`.

## Main capabilities
- **Customer / Agent Portal** — domain capability or platform component.
- **Claims Service** — domain capability or platform component.
- **Policy Service** — domain capability or platform component.
- **Kafka Event Platform** — domain capability or platform component.
- **Document Processing** — domain capability or platform component.
- **Fraud Scoring** — domain capability or platform component.
- **Assessment Service** — domain capability or platform component.
- **Settlement Service** — domain capability or platform component.
- **Audit / Case History** — domain capability or platform component.

## Key event catalogue
- `ClaimRegistered`
- `CoverageValidated`
- `DocumentsProcessed`
- `FraudFlagRaised`
- `AssessmentCompleted`
- `ClaimApproved`
- `ClaimRejected`
- `SettlementCompleted`

## Partition key
`claimId` — validate key cardinality, hot-key risk, and required ordering scope before production.

## Architect's focus
Preserve a traceable claim history and human decision points. Fraud scores are signals, not necessarily automatic decisions. Ensure event access and retention comply with privacy and regulatory requirements.

## Further reading
- `documentation/architecture-overview.md`
- `documentation/event-contracts.md`
- `documentation/reliability-and-failure-handling.md`
- `documentation/security-nfr-and-operations.md`
- `documentation/architecture-decisions.md`

This is an illustrative reference architecture, not a production deployment blueprint.
