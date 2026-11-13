# Solution Architect Interview Discussion — Availability and Reliability

## Questions
1. How do you convert a vague business expectation into a measurable NFR?
2. How do you decide which dependencies belong inside an end-to-end SLO?
3. How do you validate the target under realistic peak and burst workloads?
4. What happens when a downstream dependency becomes slow rather than unavailable?
5. How do you balance cost, complexity, resilience, and performance?
6. What production evidence demonstrates that the requirement is being met?

## Scenario
For a funds-transfer API, define availability for the complete customer operation, including authentication and durable transaction acceptance. If a non-critical beneficiary-enrichment service fails, allow a safe degraded response rather than failing the transfer.

Structure answers around business impact, measurable target, architecture controls, trade-offs, test evidence, monitoring, ownership, and incident response. State assumptions explicitly.
