# Java 21 LLD engineering guidelines

Use records for immutable data carriers, sealed types when a closed hierarchy clarifies domain alternatives, switch expressions for exhaustive branching, pattern matching for readable type handling, and virtual threads for suitable blocking workloads only after measuring. Use `Clock` injection for time, immutable collections at boundaries, explicit exception semantics and JUnit 5 tests. Do not adopt language features merely for novelty.
