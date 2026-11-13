# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Entity | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Value Object | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Aggregate | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Aggregate Root | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Domain Service | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Domain Event | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Repository | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Bounded Context | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Anti-Corruption Layer | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Ubiquitous Language | Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Keep aggregates small and protect invariants inside aggregate boundaries. Use domain events for meaningful state changes and bounded contexts to clarify ownership, not merely to split code.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
