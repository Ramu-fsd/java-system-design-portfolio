# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Records | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Sealed Types | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Pattern Matching | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Immutability | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Functional Composition | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Optional | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Streams | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Text Blocks | Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Use records for transparent data carriers/value objects, sealed hierarchies for closed domain alternatives, and pattern matching for readable branching. Avoid using Optional for entity fields or method parameters by default.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
