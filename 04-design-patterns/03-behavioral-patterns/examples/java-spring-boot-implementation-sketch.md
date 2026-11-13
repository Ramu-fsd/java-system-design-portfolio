# Java 21 Implementation Sketch — Behavioral Patterns

    ## Example: PaymentRoutingStrategy

    ```java
    public interface PaymentRoutingStrategy {
    boolean supports(Payment payment);
    RouteResult route(Payment payment);
}
public final class RoutingService {
    private final List<PaymentRoutingStrategy> strategies;
    public RoutingService(List<PaymentRoutingStrategy> strategies) {
        this.strategies = List.copyOf(strategies);
    }
    public RouteResult route(Payment payment) {
        return strategies.stream().filter(s -> s.supports(payment)).findFirst()
            .orElseThrow(() -> new IllegalStateException("No route"))
            .route(payment);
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
    Selecting fraud rules, routing payments, orchestrating approval steps and publishing domain events.

    > This is a focused sketch, not a complete runnable application. Add package declarations, imports, collaborators, configuration and tests before execution.
