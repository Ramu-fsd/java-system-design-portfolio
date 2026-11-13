# Trade-offs and Anti-Patterns

Trade-offs include redundancy versus cost, retries versus overload amplification, strong consistency versus latency/availability, aggressive autoscaling versus downstream pressure, and telemetry detail versus privacy/retention cost.

Anti-patterns:
- Treating infrastructure health as proof of business-journey availability.
- Choosing targets without workload, percentile, or boundary.
- Retrying non-idempotent financial operations blindly.
- Treating cache or event stream as the authoritative ledger.
- Declaring DR complete after backup validation only.
- Scaling application replicas without testing dependency capacity.

State who accepts each trade-off, how it is monitored, and what threshold triggers action.
