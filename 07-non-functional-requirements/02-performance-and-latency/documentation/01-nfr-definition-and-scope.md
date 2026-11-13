# NFR Definition and Scope — Performance and Latency

## Objective
Translate user experience into measurable latency, throughput, concurrency, and resource objectives.

## Business context
Latency targets must name the operation, percentile, workload, and measurement boundary. A target without a workload profile is not testable.

## Questions to clarify
- Which user journey or business capability is being protected?
- What is the business impact if the requirement is missed?
- What are normal, peak, burst, and degraded operating conditions?
- Which dependencies are inside the measurement boundary?
- Who owns the target, evidence, exception, and risk acceptance?

## Requirement statement template
For **[journey/service]**, under **[workload]**, the system shall achieve **[measurable target]**, measured at **[boundary and percentile/window]**, validated by **[method]**, owned by **[team/role]**.
