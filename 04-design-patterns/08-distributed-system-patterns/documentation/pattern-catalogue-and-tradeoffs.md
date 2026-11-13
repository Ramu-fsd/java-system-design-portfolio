# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Saga | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Transactional Outbox | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| CQRS | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Event Sourcing | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Idempotent Consumer | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Circuit Breaker | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Bulkhead | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Retry with Backoff | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Leader Election | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Distributed Lock | Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Assume at-least-once delivery. Make consumers idempotent, use an outbox/CDC for reliable publication, define saga compensation, and set retry budgets. Avoid claiming end-to-end exactly-once across independent systems.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
