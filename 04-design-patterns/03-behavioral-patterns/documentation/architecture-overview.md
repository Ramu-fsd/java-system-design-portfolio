# Behavioral Patterns: Architecture Overview

## Context
Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events.

## Intent
Apply the patterns in this category to isolate decisions, clarify responsibilities and make change safer.

## Pattern inventory
Strategy, Observer, Command, Template Method, Chain of Responsibility, State, Specification, Mediator, Visitor, Iterator.

## Design guidance
Use Strategy when behavior varies by policy, Chain of Responsibility for ordered checks, State when transitions are explicit, and Command for auditable operations. Keep chains observable and deterministic.

## Quality attributes
- **Maintainability:** cohesive responsibilities and explicit contracts.
- **Testability:** isolate collaborators behind stable interfaces.
- **Reliability:** define failure behavior and safe defaults.
- **Security:** validate inputs, authorize operations and protect sensitive data.
- **Observability:** log decisions with correlation identifiers; expose metrics and traces.

## Review questions
- What problem does the pattern solve?
- Which simpler alternative was considered?
- What new coupling, runtime cost or operational burden does it introduce?
- How will it be tested under failure and load?
