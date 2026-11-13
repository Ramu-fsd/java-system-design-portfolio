# High-Level Design — Ride Booking Platform

## Business problem
Match riders and drivers in near real time, manage trip state, pricing, location updates and payment settlement.

## Actors
Rider, driver, dispatch service, maps provider, payment provider, support agent

## Logical components
Rider API, Driver API, Location Ingestion, Dispatch/Matching, Pricing, Trip Service, Maps Adapter, Payment, Notification

## Main business flow
Driver location updates stream into a geo index; rider requests trip; matching selects eligible nearby drivers; acceptance atomically claims the trip; trip state events update clients; payment settles after completion.

## Architecture boundaries
- Synchronous path: authentication, validation, authorization and durable command acceptance.
- Asynchronous path: events, projections, notifications and long-running work.
- External integrations: provider adapters, explicit timeouts and contract validation.
- Data ownership: each service owns its authoritative write model.

## Technology mapping
- Java 21 and Spring Boot for domain and application services.
- Kafka/Confluent for asynchronous events where decoupling is valuable.
- PostgreSQL or Oracle for transactional relational data; other stores only for demonstrated access patterns.
- Redis for cache or ephemeral coordination, never as the sole financial source of truth.
- ROSA/OpenShift on AWS for container workloads.
- Jenkins/Bitbucket and Terraform for controlled delivery and infrastructure.

## Key design decisions
Use geo-partitioned location indexing and regional dispatch; claim trip with atomic conditional update; isolate high-volume telemetry from transactional trip records.
