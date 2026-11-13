# Structural Patterns: Architecture Overview

## Context
Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic.

## Intent
Apply the patterns in this category to isolate decisions, clarify responsibilities and make change safer.

## Pattern inventory
Adapter, Decorator, Proxy, Facade, Composite, Bridge, Flyweight.

## Design guidance
Use adapters at external-system boundaries, decorators for composable behavior, and facades to simplify subsystem APIs. Avoid excessive indirection that hides important behavior.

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
