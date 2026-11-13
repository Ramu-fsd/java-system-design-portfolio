# Java 21 Implementation Sketch — Structural Patterns

    ## Example: PaymentProvider

    ```java
    public interface PaymentProvider {
    PaymentResult submit(PaymentRequest request);
}
public final class LegacyRailAdapter implements PaymentProvider {
    private final LegacyRailClient client;
    public LegacyRailAdapter(LegacyRailClient client) { this.client = client; }
    public PaymentResult submit(PaymentRequest request) {
        return client.execute(request.toLegacyMessage()).toPaymentResult();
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
    Integrating legacy payment rails behind a stable interface and adding cross-cutting behavior without changing core business logic.

    > This is a focused sketch, not a complete runnable application. Add package declarations, imports, collaborators, configuration and tests before execution.
