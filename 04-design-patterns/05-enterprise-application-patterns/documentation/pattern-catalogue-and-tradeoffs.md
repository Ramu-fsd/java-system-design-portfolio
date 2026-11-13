# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Repository | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Service Layer | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Data Transfer Object | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Unit of Work | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Identity Map | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Lazy Load | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Table Module | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Transaction Script | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Domain Model | Separating API contracts, business use cases and persistence concerns in Spring Boot services. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Keep controllers thin, put use-case orchestration in application services, and isolate persistence behind repositories. Do not expose JPA entities as public API contracts.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
