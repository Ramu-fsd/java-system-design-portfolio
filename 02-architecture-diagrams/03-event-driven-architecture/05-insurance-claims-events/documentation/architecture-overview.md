# Insurance Claims Lifecycle Events — Architecture Overview

## Context
Coordinate claim intake, policy validation, document processing, fraud scoring, assessment, approval, settlement, and customer updates.

## Components
- **Customer / Agent Portal** — domain capability or platform component.
- **Claims Service** — domain capability or platform component.
- **Policy Service** — domain capability or platform component.
- **Kafka Event Platform** — domain capability or platform component.
- **Document Processing** — domain capability or platform component.
- **Fraud Scoring** — domain capability or platform component.
- **Assessment Service** — domain capability or platform component.
- **Settlement Service** — domain capability or platform component.
- **Audit / Case History** — domain capability or platform component.

## Event flow
1. A user, upstream system, or device initiates a business command.
2. The owning service validates the command and commits its local state.
3. The service records an outbox event in the same local transaction where applicable.
4. A relay/CDC process publishes the event to the broker.
5. Independent consumer groups react and update only their own data stores.
6. The platform tracks business completion, failures, and reconciliation independently of transport acknowledgement.

## Domain-specific considerations
Preserve a traceable claim history and human decision points. Fraud scores are signals, not necessarily automatic decisions. Ensure event access and retention comply with privacy and regulatory requirements.

## Ownership boundaries
Each service owns its schema and write model. Consumers may maintain read models or projections, but must not write into another service's database. Cross-service workflows use events, commands, and explicit process state.
