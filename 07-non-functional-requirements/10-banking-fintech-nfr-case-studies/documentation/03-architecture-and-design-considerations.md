# Architecture and Design Considerations — Banking and Fintech NFR Case Studies

## Design considerations
1. Separate authorization, acceptance, settlement, posting, and notification states; define the exact success boundary.
2. Specify transaction integrity, idempotency, duplicate prevention, auditability, reconciliation, and traceability.
3. Define peak and burst traffic for payroll, market open/close, batch windows, and month-end.
4. Protect customer and financial data with classification, least privilege, encryption, retention, and controlled access.
5. Design operational controls for suspense states, delayed processors, partial outages, and manual repair.

## Dependency analysis
For each dependency document criticality, timeout/deadline, failure modes, isolation mechanism, and recovery approach.

## Architecture decision prompts
- Which quality attribute is optimized?
- Which alternatives were considered?
- What are the cost, complexity, security, and operational trade-offs?
- What assumptions and capacity limits apply?
- What evidence would cause the decision to be revisited?

For OpenShift/ROSA on AWS, align pod replicas, requests/limits, probes, autoscaling, disruption budgets, topology spread, ingress, secrets, and telemetry. Validate downstream capacity before scaling pods.
