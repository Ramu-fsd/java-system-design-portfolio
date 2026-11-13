# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Adapter | Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Decorator | Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Proxy | Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Facade | Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Composite | Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Bridge | Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Flyweight | Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Use adapters at external-system boundaries, decorators for composable behavior, and facades to simplify subsystem APIs. Avoid excessive indirection that hides important behavior.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
