# NFR Definition and Scope — Resilience and Fault Tolerance

## Objective
Keep critical business operations safe when dependencies slow down, fail, or return invalid responses.

## Business context
Retries can amplify an outage. Retry policy must consider operation safety, deadline, downstream capacity, and whether the request may already have committed.

## Questions to clarify
- Which user journey or business capability is being protected?
- What is the business impact if the requirement is missed?
- What are normal, peak, burst, and degraded operating conditions?
- Which dependencies are inside the measurement boundary?
- Who owns the target, evidence, exception, and risk acceptance?

## Requirement statement template
For **[journey/service]**, under **[workload]**, the system shall achieve **[measurable target]**, measured at **[boundary and percentile/window]**, validated by **[method]**, owned by **[team/role]**.
