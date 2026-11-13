# NFR Engineering Handbook

A testable NFR names the business journey, metric, target, percentile/window, workload, measurement boundary, validation method, owner, and exception process.

Example: During an agreed peak profile of 1,000 requests/second, the payment-status read API shall maintain p95 latency below 250 ms at the service edge, with an error rate below 0.1%, measured over a 30-minute steady-state window.

## Quality attribute scenario
- Source: who or what initiates the stimulus?
- Stimulus: what event occurs?
- Environment: normal, peak, degraded, or failure?
- Artifact: which component or journey is affected?
- Response: what should the system do?
- Response measure: how will success be measured?

Lifecycle: discover → quantify → design → validate → operate → review.
