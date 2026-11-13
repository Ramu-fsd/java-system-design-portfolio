# API Contracts — Order Management System

    ## Representative endpoints
    - `POST /v1/orders`
- `GET /v1/orders/{id}`
- `POST /v1/orders/{id}/cancel`
- `GET /v1/orders?customerId=`

    ## Contract standards
    - Version public APIs deliberately and maintain backward compatibility.
    - Validate content type, schema, payload size and business invariants.
    - Use OAuth 2.0/OIDC or approved service identity; enforce object-level authorization.
    - Use idempotency keys for commands that must not be duplicated.
    - Use stable pagination and ordering for collection endpoints.
    - Return 202 Accepted for genuinely asynchronous workflows and expose a status resource.
    - Publish OpenAPI specifications and contract tests.

    ## Error responses
    Use `application/problem+json` with stable error codes and a correlation identifier. Never expose stack traces or sensitive provider details.
