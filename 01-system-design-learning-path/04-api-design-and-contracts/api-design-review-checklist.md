# API Design and Contract Review Checklist

## Resource and semantics
- [ ] Resource names and boundaries reflect business concepts.
- [ ] HTTP methods and status codes have documented semantics.
- [ ] Long-running operations expose a status/resource retrieval path.
- [ ] Request and response schemas are consistent and documented.

## Correctness
- [ ] Payment/write operations define idempotency behavior.
- [ ] Same idempotency key with different payload is handled safely.
- [ ] Concurrent duplicate requests cannot create duplicate effects.
- [ ] Unknown outcomes after timeout can be reconciled.
- [ ] Amount, currency, limits, and domain validation are explicit.

## Contract quality
- [ ] Pagination has bounded page sizes and stable ordering.
- [ ] Filtering and sorting fields are allowlisted.
- [ ] Error schema and status-code conventions are consistent.
- [ ] Versioning and deprecation policy are defined.
- [ ] OpenAPI is linted and reviewed in CI.
- [ ] Consumer contract tests cover compatibility.

## Security and operations
- [ ] Authentication and resource-level authorization are enforced.
- [ ] Object ownership is checked to prevent BOLA/IDOR.
- [ ] Rate limits and payload limits are applied.
- [ ] Sensitive data is minimized and masked in logs.
- [ ] Correlation IDs and audit events are propagated.
- [ ] TLS and service identity requirements are documented.
- [ ] No credentials or secrets appear in examples or specifications.
