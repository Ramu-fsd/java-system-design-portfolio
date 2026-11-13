# NFR Definition and Scope — Scalability and Capacity

## Objective
Ensure the system can absorb expected growth and bursts without destabilizing shared dependencies.

## Business context
Horizontal Pod Autoscaler (HPA) increases replicas based on configured metrics; it does not create database capacity or guarantee end-to-end throughput.

## Questions to clarify
- Which user journey or business capability is being protected?
- What is the business impact if the requirement is missed?
- What are normal, peak, burst, and degraded operating conditions?
- Which dependencies are inside the measurement boundary?
- Who owns the target, evidence, exception, and risk acceptance?

## Requirement statement template
For **[journey/service]**, under **[workload]**, the system shall achieve **[measurable target]**, measured at **[boundary and percentile/window]**, validated by **[method]**, owned by **[team/role]**.
