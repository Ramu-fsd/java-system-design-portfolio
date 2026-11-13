# Java 21 Implementation Sketch — Modern Java Language Patterns

    ## Example: PaymentOutcome

    ```java
    public sealed interface PaymentOutcome
    permits PaymentAccepted, PaymentRejected {}
public record PaymentAccepted(String paymentId) implements PaymentOutcome {}
public record PaymentRejected(String paymentId, String reason) implements PaymentOutcome {}

static String describe(PaymentOutcome outcome) {
    return switch (outcome) {
        case PaymentAccepted a -> "Accepted: " + a.paymentId();
        case PaymentRejected r -> "Rejected: " + r.reason();
    };
}
    ```

    ## How to evolve this example
    - Add domain-specific validation and error types.
    - Write focused unit tests for invariants and edge cases.
    - Add an integration test for framework or infrastructure boundaries.
    - Add metrics and structured logging without exposing sensitive fields.
    - Document concurrency, transaction and retry semantics where applicable.

    ## Banking/fintech application
    Modeling domain values and outcomes clearly with Java 21 language features while retaining explicit validation and error handling.

    > This is a focused sketch, not a complete runnable application. Add package declarations, imports, collaborators, configuration and tests before execution.
