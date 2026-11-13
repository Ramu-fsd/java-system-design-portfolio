# NFR Definition and Scope — Maintainability and Deployability

## Objective
Keep systems changeable, testable, supportable, and safely deployable over their expected lifetime.

## Business context
A deployment strategy must account for old and new application versions running simultaneously and for irreversible data changes.

## Questions to clarify
- Which user journey or business capability is being protected?
- What is the business impact if the requirement is missed?
- What are normal, peak, burst, and degraded operating conditions?
- Which dependencies are inside the measurement boundary?
- Who owns the target, evidence, exception, and risk acceptance?

## Requirement statement template
For **[journey/service]**, under **[workload]**, the system shall achieve **[measurable target]**, measured at **[boundary and percentile/window]**, validated by **[method]**, owned by **[team/role]**.
