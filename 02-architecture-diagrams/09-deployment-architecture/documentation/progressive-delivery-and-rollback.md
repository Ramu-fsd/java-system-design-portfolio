# Progressive Delivery and Rollback

## Rolling deployment
Gradually replaces old replicas. Simple and resource-efficient, but mixed versions coexist; compatibility is required.

## Blue-green
Runs old and new environments side by side and switches traffic after validation. Requires extra capacity and careful session/data handling.

## Canary
Sends a small traffic percentage to a candidate and expands based on health. Requires traffic control, reliable telemetry and a defined bake period.

## Database compatibility
Use expand-and-contract migrations: add backward-compatible schema first, deploy code that supports old and new forms, migrate data, then remove obsolete schema in a later release. Do not assume application rollback can reverse committed data changes.

## Rollback criteria
Define thresholds for error rate, latency, saturation and business failures. Include operator override, in-flight request handling, event compatibility and evidence capture.
