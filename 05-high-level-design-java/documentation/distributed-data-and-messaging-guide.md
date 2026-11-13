# Distributed Data and Messaging Guide

- Define authoritative owner for each business entity.
- Use transactional outbox or CDC to bridge database commit and event publication.
- Expect at-least-once delivery; make consumers idempotent.
- Choose Kafka keys to preserve required per-entity ordering and avoid hot partitions.
- Use schema compatibility rules and event versioning.
- Model sagas with explicit states, timeout handling, compensation and reconciliation.
- Avoid cross-service distributed transactions unless there is a compelling, supportable reason.
