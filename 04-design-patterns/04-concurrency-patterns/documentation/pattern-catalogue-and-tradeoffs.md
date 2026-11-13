# Pattern Catalogue and Trade-offs

    | Pattern | Typical use | Main benefit | Watch-out |
    |---|---|---|---|
    | Producer-Consumer | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Thread Pool | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Read-Write Lock | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Immutable Object | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Fork-Join | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Guarded Suspension | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Double-Checked Locking | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |
| Actor Model | Processing high-volume transaction workloads while controlling contention, back-pressure and shared-state access. | Clearer separation of concerns | Added complexity; avoid applying without a concrete need |

    ## Selection guidance
    Prefer immutable messages and bounded executors. Use virtual threads for suitable blocking workloads, but still bound downstream concurrency and database connection usage. Synchronization does not replace transaction design.

    ## Do not use a pattern when
    - A simple function or direct dependency is easier to understand.
    - The abstraction hides business rules or makes debugging difficult.
    - The pattern is being added only to satisfy a checklist.
