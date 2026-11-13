# Implementation Sketch

This is an implementation starting point, not a complete production application. Adapt package names, contracts, persistence, security and error mapping to the chosen pattern.

```java
// Java 21 / Spring Boot illustrative service boundary
public interface OperationPort {
    OperationResult execute(OperationCommand command);
}

public record OperationCommand(String requestId, String businessKey) {}
public record OperationResult(String status, String reference) {}

@Service
public class OperationService {
    private final OperationPort operationPort;

    public OperationService(OperationPort operationPort) {
        this.operationPort = operationPort;
    }

    public OperationResult execute(OperationCommand command) {
        Objects.requireNonNull(command, "command");
        if (command.requestId() == null || command.requestId().isBlank()) {
            throw new IllegalArgumentException("requestId is required");
        }
        return operationPort.execute(command);
    }
}
```

For production, add bean validation, authorization, idempotency persistence, transaction boundaries, timeouts, structured telemetry and tests appropriate to the selected pattern.
