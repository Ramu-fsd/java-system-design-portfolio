# Modern Java Language Patterns: Architecture Overview

## Context
Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling.

## Intent
Apply the patterns in this category to isolate decisions, clarify responsibilities and make change safer.

## Pattern inventory
Records, Sealed Types, Pattern Matching, Immutability, Functional Composition, Optional, Streams, Text Blocks.

## Design guidance
Use records for transparent data carriers/value objects, sealed hierarchies for closed domain alternatives, and pattern matching for readable branching. Avoid using Optional for entity fields or method parameters by default.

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
