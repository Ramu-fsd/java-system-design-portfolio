# API contracts — Warehouse slot management

The current Java project exposes service methods rather than an HTTP server. The following REST contract is a recommended adapter boundary.

| Method | Resource | Purpose | Typical response |
|---|---|---|---|
| POST | `/assignments` | Create | `201 Created` with resource |
| GET | `/assignments/{id}` | Retrieve | `200 OK` |
| POST | `/assignments/{id}/confirm` | Progress lifecycle | `200 OK` |
| GET | `/assignments` | List | `200 OK` with page |

## Request example
```json
{
  "itemId": "sample-itemId",
  "warehouseId": "sample-warehouseId",
  "slotId": "sample-slotId"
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
