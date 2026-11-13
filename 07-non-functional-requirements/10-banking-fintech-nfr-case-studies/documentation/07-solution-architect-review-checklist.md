# Solution Architect Review Checklist — Banking and Fintech NFR Case Studies

- [ ] Business journey and criticality documented.
- [ ] NFR statements measurable and testable.
- [ ] Workload, data volume, peak, burst, and growth assumptions recorded.
- [ ] Measurement boundary and dependency map clear.
- [ ] Failure modes and degraded behavior documented.
- [ ] Security, privacy, audit, and data correctness reviewed.
- [ ] Recovery paths and operational ownership defined.
- [ ] Test evidence demonstrates agreed targets.
- [ ] Residual risks and exceptions have named approvers.

## Topic prompts
- Separate authorization, acceptance, settlement, posting, and notification states; define the exact success boundary.
- Specify transaction integrity, idempotency, duplicate prevention, auditability, reconciliation, and traceability.
- Define peak and burst traffic for payroll, market open/close, batch windows, and month-end.
- Protect customer and financial data with classification, least privilege, encryption, retention, and controlled access.
- Design operational controls for suspense states, delayed processors, partial outages, and manual repair.
