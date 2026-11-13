# Requirements and use cases — Student attendance management

## Problem statement
Provide a focused domain model for student attendance management, with explicit lifecycle management and predictable behavior under concurrent requests.

## Actors
- Primary user or operator initiating a attendance.
- Authorized staff/service responsible for progressing the lifecycle.
- Downstream systems that may receive state-change notifications.

## Functional requirements
1. Validate mandatory identifiers and request attributes.
2. Create a new attendance in the `REQUESTED` state.
3. Retrieve a attendance by identifier.
4. Progress eligible requests through a controlled state transition.
5. List records in deterministic creation order.
6. Reject invalid input, unknown identifiers and illegal transitions.

## Core use cases
| Use case | Trigger | Expected result |
|---|---|---|
| Create | Client submits valid details | New identifier and `REQUESTED` state |
| Retrieve | Client requests an identifier | Current domain snapshot |
| Progress | Authorized actor invokes transition | State becomes `CONFIRMED` |
| Invalid transition | Actor invokes operation in terminal state | Explicit domain error |

## Non-functional requirements
- Correctness and consistency take priority over throughput for state-changing operations.
- Operations should be observable through structured logs and metrics.
- Sensitive identifiers and personal data must not be written to logs.
- Production persistence must enforce uniqueness and state invariants.
