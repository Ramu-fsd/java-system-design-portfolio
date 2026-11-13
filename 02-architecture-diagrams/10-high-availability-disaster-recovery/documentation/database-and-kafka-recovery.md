# Database and Kafka Recovery Considerations

## Relational databases
Define synchronous/asynchronous replication, failover authority, backup/PITR, transaction log retention, consistency checks, promotion rules and split-brain prevention. Test restore to an isolated environment.

## Banking ledger
Preserve authoritative journal integrity and unique transaction references. Validate balanced postings, sequence/commit state and downstream reconciliation. Use compensating entries for business corrections; never silently rewrite financial history.

## Kafka
Document cluster/replication topology, replication factor, ISR, producer acknowledgement, retention, consumer offsets, schema registry and replay dependencies. Cross-region replication is not automatically equivalent to a globally consistent transaction.

## Recovery sequence
Recover identity/network/keys, database and broker dependencies in order; then applications and consumers. Reconcile in-flight work and external partner state before declaring business recovery complete.
