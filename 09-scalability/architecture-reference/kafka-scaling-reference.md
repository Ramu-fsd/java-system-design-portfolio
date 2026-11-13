# Kafka Scaling Reference

Partition count bounds parallelism for a consumer group on a topic. Partition keys affect ordering and distribution; hot keys create skew. Measure broker throughput, partition leadership, consumer lag, oldest-event age, processing time, and downstream write capacity.

Adding consumers cannot fix a slow database or provide parallelism beyond available partitions. Maintain idempotent consumers and safe retry/DLQ handling.
