# Creational Patterns: Architecture Overview

## Context
Constructing complex banking objects such as payment instructions, account products and notification providers.

## Intent
Apply the patterns in this category to isolate decisions, clarify responsibilities and make change safer.

## Pattern inventory
Singleton, Factory Method, Abstract Factory, Builder, Prototype, Static Factory Method.

## Design guidance
Prefer dependency-injected, lifecycle-managed components over hand-rolled global singletons. Use builders for validated immutable request objects and factories when construction varies by provider or product.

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
