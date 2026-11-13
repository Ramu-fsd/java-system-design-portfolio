# Solution Architect Interview Discussion — Performance and Latency

## Questions
1. How do you convert a vague business expectation into a measurable NFR?
2. How do you decide which dependencies belong inside an end-to-end SLO?
3. How do you validate the target under realistic peak and burst workloads?
4. What happens when a downstream dependency becomes slow rather than unavailable?
5. How do you balance cost, complexity, resilience, and performance?
6. What production evidence demonstrates that the requirement is being met?

## Scenario
Example: payment-status read p95 below 250 ms and p99 below 700 ms at 1,500 requests/second, under a stated payload and data-volume profile. Treat these as example targets, not universal banking standards.

Structure answers around business impact, measurable target, architecture controls, trade-offs, test evidence, monitoring, ownership, and incident response. State assumptions explicitly.
