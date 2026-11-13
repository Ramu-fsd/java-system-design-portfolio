# Architecture Decision Record — Creational Patterns

## Status
Proposed reference decision.

## Context
Constructing complex banking objects such as payment instructions, account products and notification providers.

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
