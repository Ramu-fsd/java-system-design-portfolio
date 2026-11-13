# Solution Architect — HA/DR Interview Guide

## 1. HA versus DR?
HA reduces interruption within a failure domain; DR restores service after a major disruption. Backup and business continuity are separate capabilities.

## 2. Explain RTO and RPO.
RTO is the target time to restore service. RPO is the acceptable data-loss window. Both must be agreed per business process and proven in tests.

## 3. Multi-AZ versus multi-region?
Multi-AZ protects against selected availability-zone failures within a region. Multi-region DR addresses broader regional disruption and requires separate data, network, identity and operational recovery.

## 4. Active-passive versus active-active?
Active-passive has a primary and standby recovery environment. Active-active serves traffic in multiple regions but requires explicit data ownership, consistency and conflict handling.

## 5. How do you protect a banking ledger?
Use an authoritative transactional ledger, immutable balanced postings, unique references, controlled replication/promotion and post-recovery reconciliation. Avoid dual-writable ledger designs without a proven consistency model.

## 6. Is replication a backup?
No. Replication may reproduce accidental deletion or corruption. Maintain protected backups and test point-in-time restore.

## 7. How do you test DR?
Run tabletop and technical exercises, record actual RTO/RPO, validate integrity and reconciliation, test failback and track remediation to closure.

## 8. How do you make ROSA resilient?
Spread pods across zones, set probes and disruption budgets, maintain capacity headroom, protect dependencies and build a separate regional recovery environment when required.
