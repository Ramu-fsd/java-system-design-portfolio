# Observability and operations — Hospital bed and ICU management

## Logs
Use structured logs with correlation/trace IDs, operation name, outcome and latency. Do not log secrets or sensitive payloads.

## Metrics
Recommended metrics include:
- Request count and error rate by operation.
- Latency percentiles (p50/p95/p99).
- Invalid transition and conflict counts.
- Queue depth or resource contention where relevant.
- Persistence latency, connection pool saturation and downstream failures.

## Tracing
Propagate trace context across API, service, database and messaging boundaries. Use OpenTelemetry-compatible instrumentation.

## Operational readiness
Define health/readiness checks, graceful shutdown, timeout budgets, retry limits, runbooks, backup/restore procedures and incident ownership. Alert on user-impacting symptoms and SLO burn, not every transient exception.
