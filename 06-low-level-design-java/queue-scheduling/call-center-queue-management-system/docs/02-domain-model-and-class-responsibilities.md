# Domain model and class responsibilities — Call center queue management

## Domain entity
`CallTicket` is an immutable record containing:
- `id`: unique identifier.
- `customerId`, `skill`, `agentId`: validated business attributes for the use case.
- `status`: lifecycle state.
- `createdAt`: creation timestamp from an injected `Clock`.

## Components
| Component | Responsibility | Should not do |
|---|---|---|
| `CallTicket` | Hold validated domain state | Perform I/O or orchestration |
| `CallCenterQueueService` | Coordinate use cases and guarded transitions | Contain transport-specific HTTP concerns |
| `CallCenterQueueApplication` | Wire dependencies and demonstrate execution | Own business rules |
| Repository (future seam) | Persist and retrieve aggregates | Decide business policy |

## Invariants
- Required string fields are non-null and non-blank.
- State is never mutated in place; transitions create a new snapshot.
- Unknown identifiers are rejected.
- Only eligible states may progress.

## Suggested production decomposition
Introduce a domain aggregate, repository interface, application service, domain policy, and outbound ports when persistence, external integrations or multiple use cases grow.
