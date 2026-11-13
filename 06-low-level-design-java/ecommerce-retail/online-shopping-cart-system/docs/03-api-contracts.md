# API contracts — Online shopping cart

The current Java project exposes service methods rather than an HTTP server. The following REST contract is a recommended adapter boundary.

| Method | Resource | Purpose | Typical response |
|---|---|---|---|
| POST | `/carts` | Create | `201 Created` with resource |
| GET | `/carts/{id}` | Retrieve | `200 OK` |
| POST | `/carts/{id}/confirm` | Progress lifecycle | `200 OK` |
| GET | `/carts` | List | `200 OK` with page |

## Request example
```json
{
  "customerId": "sample-customerId",
  "productId": "sample-productId",
  "quantity": "sample-quantity"
}
```

## Error mapping
- `400 Bad Request`: malformed input or validation failure.
- `404 Not Found`: identifier does not exist.
- `409 Conflict`: state transition or uniqueness conflict.
- `401/403`: unauthenticated or unauthorized caller.
- `429 Too Many Requests`: caller or tenant rate limit exceeded.

## Contract guidance
Use DTOs rather than exposing domain records directly. Add pagination, request correlation IDs, idempotency keys for retryable commands, and versioned API evolution rules.
