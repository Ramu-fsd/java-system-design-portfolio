# Java 21 Patterns Quick Reference

- Records: concise immutable data carriers; validate in compact constructors.
- Sealed classes/interfaces: constrain a hierarchy to known variants.
- Pattern matching for switch: express exhaustive branching over closed types.
- Virtual threads: useful for high-concurrency blocking I/O; still bound DB and downstream concurrency.
- Sequenced collections: use ordered collection operations where encounter order matters.
- Text blocks: readable multi-line strings; do not embed secrets.
- Streams: use for declarative transformations; avoid side effects and overcomplicated pipelines.

Confirm the exact JDK and framework support in the target runtime.
