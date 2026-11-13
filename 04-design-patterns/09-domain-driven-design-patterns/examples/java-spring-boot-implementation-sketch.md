# Java 21 Implementation Sketch — Domain-Driven Design Patterns

    ## Example: MoneyValueObject

    ```java
    public record Money(BigDecimal amount, Currency currency) {
    public Money {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
        if (amount.scale() > currency.getDefaultFractionDigits())
            throw new IllegalArgumentException("Unsupported precision");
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
    Modeling customer, account, payment and ledger domains with clear ownership and enforceable business invariants.

    > This is a focused sketch, not a complete runnable application. Add package declarations, imports, collaborators, configuration and tests before execution.
