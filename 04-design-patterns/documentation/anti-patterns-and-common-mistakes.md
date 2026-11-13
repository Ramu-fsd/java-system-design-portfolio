# Anti-Patterns and Common Mistakes

- Singleton used as global mutable state.
- Factory added when direct construction is clearer.
- Anemic domain model where invariants are scattered.
- God object or service with too many responsibilities.
- Inheritance used where composition is safer.
- Retry without timeout, backoff, jitter or idempotency.
- Distributed lock used as a substitute for sound data ownership.
- CQRS or microservices introduced without a measurable need.
- Spring self-invocation assumed to trigger proxy-based @Transactional advice.
- Catch-and-ignore exceptions or log sensitive payment/customer data.

Review the problem first; patterns are tools, not goals.
