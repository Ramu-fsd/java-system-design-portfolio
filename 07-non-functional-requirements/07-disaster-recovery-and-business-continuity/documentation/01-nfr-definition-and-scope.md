# NFR Definition and Scope — Disaster Recovery and Business Continuity

## Objective
Recover critical services and data within business-approved recovery objectives after a major disruption.

## Business context
Multi-AZ improves availability within a region; it is not by itself a multi-region disaster-recovery strategy.

## Questions to clarify
- Which user journey or business capability is being protected?
- What is the business impact if the requirement is missed?
- What are normal, peak, burst, and degraded operating conditions?
- Which dependencies are inside the measurement boundary?
- Who owns the target, evidence, exception, and risk acceptance?

## Requirement statement template
For **[journey/service]**, under **[workload]**, the system shall achieve **[measurable target]**, measured at **[boundary and percentile/window]**, validated by **[method]**, owned by **[team/role]**.
