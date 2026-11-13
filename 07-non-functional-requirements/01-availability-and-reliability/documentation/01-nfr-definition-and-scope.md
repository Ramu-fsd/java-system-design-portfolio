# NFR Definition and Scope — Availability and Reliability

## Objective
Design services to meet explicit uptime objectives, reduce single points of failure, and recover safely from component failures.

## Business context
Availability is an end-to-end property. A highly available application tier can still be unavailable when its database, identity provider, DNS, or a critical downstream dependency fails.

## Questions to clarify
- Which user journey or business capability is being protected?
- What is the business impact if the requirement is missed?
- What are normal, peak, burst, and degraded operating conditions?
- Which dependencies are inside the measurement boundary?
- Who owns the target, evidence, exception, and risk acceptance?

## Requirement statement template
For **[journey/service]**, under **[workload]**, the system shall achieve **[measurable target]**, measured at **[boundary and percentile/window]**, validated by **[method]**, owned by **[team/role]**.
