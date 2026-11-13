# Java 21 Implementation Sketch — Distributed System Patterns

    ## Example: IdempotentEventConsumer

    ```java
    @Transactional
public void handle(PaymentRequested event) {
    if (processedEventRepository.existsById(event.eventId())) return;
    paymentService.apply(event);
    processedEventRepository.save(new ProcessedEvent(event.eventId()));
}
    ```

    ## How to evolve this example
    - Add domain-specific validation and error types.
    - Write focused unit tests for invariants and edge cases.
    - Add an integration test for framework or infrastructure boundaries.
    - Add metrics and structured logging without exposing sensitive fields.
    - Document concurrency, transaction and retry semantics where applicable.

    ## Banking/fintech application
    Coordinating payment, ledger, notification and risk services across independent data stores and Kafka topics.

    > This is a focused sketch, not a complete runnable application. Add package declarations, imports, collaborators, configuration and tests before execution.
