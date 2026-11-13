# Banking and Fintech NFR Case Studies

## Purpose
Apply NFR methods to high-integrity financial workflows with explicit business risk and regulatory considerations.

## Key architecture considerations
- Separate authorization, acceptance, settlement, posting, and notification states; define the exact success boundary.
- Specify transaction integrity, idempotency, duplicate prevention, auditability, reconciliation, and traceability.
- Define peak and burst traffic for payroll, market open/close, batch windows, and month-end.
- Protect customer and financial data with classification, least privilege, encryption, retention, and controlled access.
- Design operational controls for suspense states, delayed processors, partial outages, and manual repair.

## Real-world example
Use separate profiles for fund transfer, card authorization, payment orchestration, digital wallet, trading, and customer/party reference data.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
