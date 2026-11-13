# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Layered Architecture | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Hexagonal Architecture | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Clean Architecture | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Onion Architecture | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Modular Monolith | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Microkernel | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Event-Driven Architecture | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Microservices | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Pipes and Filters | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| CQRS Architecture | Choosing a maintainable structure for Java services and enterprise platforms, from modular monoliths to distributed systems. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Choose the simplest architecture that meets quality attributes. Enforce dependency direction, keep domain logic independent of infrastructure, and justify microservices with team, scale and deployment needs.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
