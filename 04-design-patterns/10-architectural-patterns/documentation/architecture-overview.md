# Architectural Patterns: Architecture Overview

## Context
Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems.

## Intent
Apply the patterns in this category to isolate decisions, clarify responsibilities and make change safer.

## Pattern inventory
Layered Architecture, Hexagonal Architecture, Clean Architecture, Onion Architecture, Modular Monolith, Microkernel, Event-Driven Architecture, Microservices, Pipes and Filters, CQRS Architecture.

## Design guidance
Choose the simplest architecture that meets quality attributes. Enforce dependency direction, keep domain logic independent of infrastructure, and justify microservices with team, scale and deployment needs.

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
