# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Dependency Injection | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Proxy and AOP | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Template | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Repository | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| FactoryBean | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Application Events | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Configuration Properties | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Chain of Responsibility | Applying framework-supported patterns for transaction boundaries, security, configuration and integration in Spring Boot applications. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Understand that @Transactional and many AOP features rely on proxies; self-invocation can bypass proxy advice. Prefer constructor injection, explicit configuration and focused beans.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
