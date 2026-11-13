# Enterprise Integration Patterns

## Common patterns
- API-led integration: reusable, governed APIs with clear product ownership.
- Backend for Frontend: client-specific aggregation and payload shaping.
- Anti-corruption layer: isolates a domain from legacy models and protocols.
- Message broker / pub-sub: asynchronous fan-out and temporal decoupling.
- Transactional outbox / CDC: reliable publication of committed changes.
- Saga / process manager: coordinates multi-step distributed business processes with compensations.
- Strangler: incrementally replaces legacy capabilities behind stable interfaces.
- Managed file transfer: controlled batch exchange with integrity and acknowledgement controls.

## Selection guide
Choose by interaction latency, coupling, transaction boundary, delivery semantics, throughput, partner capability, operational maturity and recovery needs. Avoid adopting a pattern without defining its failure behavior.
