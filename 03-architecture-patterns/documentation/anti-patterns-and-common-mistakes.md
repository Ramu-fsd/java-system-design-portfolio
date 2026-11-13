# Architecture Anti-Patterns and Common Mistakes

- **Distributed monolith:** services are separately deployed but tightly coupled at runtime and release time.
- **Shared database across services:** undermines data ownership and independent evolution.
- **Retry without bounds:** amplifies outages and creates retry storms.
- **Cache as source of truth:** risks loss or stale financial state.
- **Dual-writable ledger across regions:** creates reconciliation and consistency hazards.
- **Overusing event sourcing:** adds schema, replay, projection and operational complexity without a business need.
- **Premature microservices:** increases deployment, observability and support costs before boundaries are understood.
- **One-size-fits-all canonical model:** creates coupling and compromises domain semantics.
- **Blind autoscaling:** can overwhelm databases, downstream systems or fixed Kafka partition counts.
- **Security by gateway only:** misses service-level authorization and east-west trust controls.
