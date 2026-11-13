# Architecture Decision Record — Behavioral Patterns

## Status
Proposed reference decision.

## Context
Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events.

## Decision
Use the smallest pattern set from this category that directly addresses the stated quality attributes. Keep domain rules explicit and infrastructure replaceable where practical.

## Alternatives
- Direct procedural implementation.
- A framework-provided abstraction.
- A more distributed or generalized design.

## Consequences
**Positive:** clearer responsibilities, test seams and shared vocabulary.

**Negative:** additional types, indirection and learning cost. Revisit if the abstraction does not simplify change.

## Validation
Verify with unit/integration tests, load tests where relevant, security review and operational feedback.
