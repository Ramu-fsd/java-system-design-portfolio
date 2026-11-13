# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Singleton | Constructing complex banking objects such as payment instructions, account products and notification providers. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Factory Method | Constructing complex banking objects such as payment instructions, account products and notification providers. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Abstract Factory | Constructing complex banking objects such as payment instructions, account products and notification providers. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Builder | Constructing complex banking objects such as payment instructions, account products and notification providers. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Prototype | Constructing complex banking objects such as payment instructions, account products and notification providers. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Static Factory Method | Constructing complex banking objects such as payment instructions, account products and notification providers. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Prefer dependency-injected, lifecycle-managed components over hand-rolled global singletons. Use builders for validated immutable request objects and factories when construction varies by provider or product.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
