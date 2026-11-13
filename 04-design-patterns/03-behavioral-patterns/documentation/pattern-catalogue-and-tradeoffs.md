# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Strategy | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Observer | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Command | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Template Method | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Chain of Responsibility | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| State | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Specification | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Mediator | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Visitor | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Iterator | Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Use Strategy when behavior varies by policy, Chain of Responsibility for ordered checks, State when transitions are explicit, and Command for auditable operations. Keep chains observable and deterministic.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
