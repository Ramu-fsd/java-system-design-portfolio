# Horizontal and Vertical Scaling

## Purpose
Choose scale-up or scale-out strategies based on workload characteristics, limits, cost, and resilience.

## Key design considerations
- Vertical scaling increases resources per instance but has hardware and cost ceilings.
- Horizontal scaling adds instances and requires statelessness or explicit state coordination.
- Account for startup time, load distribution, session state, connection pools, and shared dependencies.
- Use load shedding and rate limits when demand exceeds safe capacity.

## Real-world scenario
Scale Spring Boot replicas horizontally only after moving session state out of process and validating DB and downstream capacity.

## Included material
Eight architecture and engineering documents, an editable Draw.io diagram, and a Mermaid flow.
