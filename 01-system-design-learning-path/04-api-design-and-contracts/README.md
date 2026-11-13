# 04 — API Design and Contracts

This module covers how to design stable, secure, evolvable APIs for enterprise systems. The examples focus on banking account and payment journeys, where correctness, idempotency, authorization, and auditability matter as much as developer experience.

## Learning objectives

- Design resource-oriented REST APIs with consistent naming and HTTP semantics.
- Define request/response contracts and validation rules.
- Apply pagination, filtering, sorting, and API versioning.
- Design idempotent write operations for safe client retries.
- Standardize errors and correlation identifiers.
- Publish and govern contracts with OpenAPI.
- Secure APIs with authentication, authorization, rate limits, and data minimization.
- Evolve APIs without breaking existing consumers.

## 1. API design principles

1. Model business resources and operations clearly.
2. Use nouns for resources and HTTP methods for standard operations.
3. Keep request and response schemas consistent.
4. Validate inputs at the boundary; enforce business invariants in the domain/service layer.
5. Make errors actionable without leaking sensitive internals.
6. Define idempotency behavior for operations that may be retried.
7. Document pagination, sorting, filtering, limits, and defaults.
8. Treat an API contract as a product with owners and consumers.
9. Design authorization at resource and operation level.
10. Version deliberately; prefer compatible evolution where possible.

## 2. Resource and endpoint design

Example resource model:

| Resource | Example endpoint | Purpose |
|---|---|---|
| Accounts | `GET /api/v1/accounts` | List caller's eligible accounts |
| Account | `GET /api/v1/accounts/{accountId}` | Retrieve account details |
| Balance | `GET /api/v1/accounts/{accountId}/balance` | Retrieve available/current balance |
| Payments | `POST /api/v1/payments` | Initiate a payment |
| Payment | `GET /api/v1/payments/{paymentId}` | Retrieve payment status |
| Payment cancellation | `POST /api/v1/payments/{paymentId}/cancellation-requests` | Request cancellation where supported |

Use HTTP semantics consistently:
- `GET` retrieves data and should not cause business side effects.
- `POST` creates a resource or invokes a command where appropriate.
- `PUT` replaces a resource representation and is idempotent by definition.
- `PATCH` applies a partial update with clearly defined semantics.
- `DELETE` removes or deactivates a resource where the domain permits it.

Do not expose internal database table names or service implementation details as public API resources.

## 3. Example payment initiation contract

Request:

```http
POST /api/v1/payments
Authorization: Bearer <access-token>
Idempotency-Key: 8d1c...client-generated-unique-value
Content-Type: application/json
X-Correlation-ID: 3e5a...
```

```json
{
  "sourceAccountId": "acc-1001",
  "beneficiaryId": "ben-2002",
  "amount": {
    "value": 1250.00,
    "currency": "INR"
  },
  "paymentReference": "RENT-NOV"
}
```

Accepted response:

```http
HTTP/1.1 202 Accepted
Location: /api/v1/payments/pay-9001
```

```json
{
  "paymentId": "pay-9001",
  "status": "ACCEPTED",
  "createdAt": "2026-11-07T10:15:30Z",
  "statusUrl": "/api/v1/payments/pay-9001"
}
```

`202 Accepted` means the request was accepted for processing; it does not mean settlement is complete. The API must document how clients retrieve later status and how terminal outcomes are represented.

## 4. Idempotency for financial commands

A network timeout can occur after the server commits a payment but before the client receives the response. The client cannot safely infer that the operation failed.

A robust idempotency design should define:
- Key scope: tenant/customer/client and operation.
- Key uniqueness and required format.
- Retention period and expiry behavior.
- Request fingerprinting: same key with a different payload should be rejected.
- Concurrent duplicate behavior.
- Stored response/status replay behavior.
- Atomic persistence of the idempotency record with the business command.
- Behavior when the original request is still processing.

Illustrative behavior:

| Request | Expected behavior |
|---|---|
| First request with key K and payload P | Validate and create one payment |
| Retry with key K and same payload P | Return original operation/result; do not create another payment |
| Retry with key K and different payload Q | Reject as idempotency-key conflict |
| Two concurrent requests with K | Only one request wins creation; the other receives deterministic in-progress or replay response |

Idempotency is not simply checking whether a key exists before writing. The key claim, command creation, and durable outcome must be coordinated to prevent races and duplicate financial effects.

## 5. Standard error contract

Use a consistent structure. RFC 9457 Problem Details is a useful standard for HTTP API errors.

Example:

```http
HTTP/1.1 422 Unprocessable Content
Content-Type: application/problem+json
```

```json
{
  "type": "https://api.example.com/problems/insufficient-funds",
  "title": "Payment cannot be completed",
  "status": 422,
  "detail": "The available balance is insufficient.",
  "instance": "/api/v1/payments",
  "code": "INSUFFICIENT_FUNDS",
  "correlationId": "3e5a..."
}
```

Guidelines:
- Use 400 for malformed or invalid request syntax/shape.
- Use 401 when authentication is missing or invalid.
- Use 403 when the caller is authenticated but not authorized.
- Use 404 when the resource is not found or intentionally concealed.
- Use 409 for a conflict such as an idempotency-key payload mismatch.
- Use 422 for a syntactically valid request that fails domain validation, where this convention is adopted.
- Use 429 for rate limiting.
- Use 5xx for server-side failures.
- Do not return stack traces, SQL, secrets, internal hostnames, or sensitive customer data.

Choose and document status-code conventions consistently across the API estate.

## 6. Pagination, filtering, and sorting

Offset pagination is simple but can become expensive and unstable for large, frequently changing datasets.

Example:

```http
GET /api/v1/payments?limit=50&offset=100&status=COMPLETED
```

Response:

```json
{
  "items": [],
  "page": {
    "limit": 50,
    "offset": 100,
    "total": 840
  }
}
```

Cursor pagination is often better for large or changing result sets:

```http
GET /api/v1/payments?limit=50&cursor=eyJjcmVhdGVkQXQiOi...
```

The cursor should be opaque to clients. Use a stable ordering key, such as `(createdAt, paymentId)`, to avoid ambiguous page boundaries. Document whether totals are exact, estimated, or omitted.

Filtering and sorting:
- Allowlist supported fields and operators.
- Validate and cap page size.
- Never interpolate arbitrary client-supplied sort expressions into SQL.
- Define default sort order and tie-breakers.
- Consider indexes aligned with common filters and ordering.

## 7. API versioning and evolution

Common strategies:
- URI versioning: `/api/v1/payments`
- Header/media-type versioning
- Query-parameter versioning

URI versioning is easy to discover and operate, but the right approach depends on organizational API standards.

Generally compatible changes:
- Add an optional response field.
- Add a new endpoint.
- Add an optional request field with a safe default, if consumer behavior remains valid.

Potentially breaking changes:
- Remove or rename a field.
- Change field type or meaning.
- Make an optional request field mandatory.
- Change enum values in a way clients cannot tolerate.
- Change authorization or error semantics.

Use consumer-driven contract tests, schema compatibility checks, deprecation notices, usage telemetry, and a migration window before removing versions.

## 8. OpenAPI and contract governance

An OpenAPI definition should capture:
- Paths and HTTP methods.
- Request and response schemas.
- Authentication schemes and scopes.
- Status codes and error schemas.
- Parameters, pagination, and validation constraints.
- Examples and descriptions.
- Deprecation and version metadata.

Recommended lifecycle:
1. Design-first contract review.
2. Generate or validate server/client interfaces where useful.
3. Lint the specification in CI.
4. Run schema and consumer contract tests.
5. Publish the approved specification.
6. Track usage and deprecate old contracts deliberately.

Do not assume generated code guarantees a good API. Human review is still needed for semantics, security, and usability.

## 9. API security and governance

- Authenticate callers using an approved identity provider and token-validation strategy.
- Authorize every operation and resource; do not rely only on gateway authentication.
- Validate ownership of account/payment identifiers to prevent IDOR/BOLA vulnerabilities.
- Apply rate limits and quotas by client, identity, and risk profile.
- Use TLS in transit; apply mTLS for service-to-service trust where required by platform policy.
- Minimize sensitive fields and mask data in logs.
- Validate payload size, content type, and input constraints.
- Maintain audit events for sensitive operations.
- Store secrets in an approved secret-management system; never embed credentials in code or OpenAPI examples.

## 10. Banking API design review checklist

- Does the endpoint represent a resource or a well-defined command?
- Are HTTP method and status-code semantics clear?
- Is the caller authorized for the specific account and operation?
- Is idempotency required, and is its concurrency behavior specified?
- Can a caller distinguish accepted, processing, completed, rejected, and unknown outcomes?
- Are amount, currency, precision, limits, and business validations explicit?
- Are errors stable, documented, and safe?
- Are pagination and sorting bounded?
- Are correlation IDs propagated?
- Is the contract backward-compatible and tested?
- Are audit, rate-limit, and data-minimization requirements met?

## 11. Architect-level interview questions

1. How would you design a payment API that safely handles client retries?
2. Why might a payment API return 202 instead of 200?
3. How do you prevent BOLA/IDOR vulnerabilities in account APIs?
4. Offset vs cursor pagination: when would you choose each?
5. What constitutes a breaking API change?
6. How do you govern API contracts across independently deployed services?
7. How should a service handle a timeout when the payment outcome is unknown?
8. Which status codes would you use for insufficient funds, duplicate idempotency key, and rate limiting?
9. How do you design APIs for long-running workflows?
10. How do you ensure an API gateway does not become the only authorization layer?

## Suggested hands-on deliverables

- `payment-api-openapi.yaml`
- `api-error-contract.md`
- `idempotency-design.md`
- `api-versioning-policy.md`
- `api-security-checklist.md`
- `consumer-contract-testing.md`

## Next module

`05-data-modeling-and-database-design` — relational modelling, transaction boundaries, indexes, query design, partitioning, data lifecycle, and banking ledger considerations.
