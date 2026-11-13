# NFR Definition and Scope — Data Integrity and Consistency

## Objective
Protect correctness, durability, traceability, and business invariants across databases, caches, and event-driven workflows.

## Business context
A distributed workflow is not automatically an ACID transaction. State the consistency model and recovery path for every cross-service business process.

## Questions to clarify
- Which user journey or business capability is being protected?
- What is the business impact if the requirement is missed?
- What are normal, peak, burst, and degraded operating conditions?
- Which dependencies are inside the measurement boundary?
- Who owns the target, evidence, exception, and risk acceptance?

## Requirement statement template
For **[journey/service]**, under **[workload]**, the system shall achieve **[measurable target]**, measured at **[boundary and percentile/window]**, validated by **[method]**, owned by **[team/role]**.
