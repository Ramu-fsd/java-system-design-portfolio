# Legacy, Hybrid and File Integration

## Legacy adapters
Encapsulate SOAP/XML, proprietary protocols, mainframe formats and legacy error semantics behind adapters or an anti-corruption layer. Avoid allowing legacy data models to spread into new domain APIs.

## Hybrid connectivity
Document network zones, routing, DNS resolution, firewalls, private connectivity, certificates, identity federation, egress and operational ownership. Define failure behavior when either side is unreachable.

## Managed file transfer
Use authenticated and encrypted transfer, checksums, manifests, control totals, atomic landing/rename, duplicate detection, schema validation, acknowledgement, quarantine, archive and retention. Never process a partially uploaded file as complete.

## Modernization
Use a strangler approach where feasible: establish a stable façade, migrate capability incrementally, compare outputs, reconcile, then retire old paths with rollback and ownership plans.
