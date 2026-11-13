# Java 21 Implementation Sketch — Creational Patterns

    ## Example: PaymentInstruction

    ```java
    public record PaymentInstruction(String id, String debtor, String creditor,
                                  long amountMinor, String currency) {
    public PaymentInstruction {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id required");
        if (amountMinor <= 0) throw new IllegalArgumentException("amount must be positive");
    }
}
    ```

    ## How to evolve this example
    - Add domain-specific validation and error types.
    - Write focused unit tests for invariants and edge cases.
    - Add an integration test for framework or infrastructure boundaries.
    - Add metrics and structured logging without exposing sensitive fields.
    - Document concurrency, transaction and retry semantics where applicable.

    ## Banking/fintech application
    Constructing complex banking objects such as payment instructions, account products and notification providers.

    > This is a focused sketch, not a complete runnable application. Add package declarations, imports, collaborators, configuration and tests before execution.
