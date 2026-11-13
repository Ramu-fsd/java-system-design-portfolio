# RTO/RPO Calculation and Business Impact Analysis

## Business impact analysis
For each process identify customer impact, financial exposure, regulatory obligations, dependencies, peak periods, manual workaround and maximum tolerable downtime.

## Objective definitions
RTO is the target time to restore service. RPO is the target point in time to which data must be recovered. Actual results must be measured in exercises.

## Recovery strategy selection
| Strategy | Typical characteristic | Trade-off |
|---|---|---|
| Backup and restore | Lowest standby cost | Longer recovery; restore capacity required |
| Pilot light | Core data/control plane prepared | Application scale-up required |
| Warm standby | Reduced-capacity environment running | Ongoing cost and scaling time |
| Hot standby | Near-ready secondary environment | Higher cost and replication complexity |
| Active-active | Multiple regions serve traffic | Data consistency and conflict complexity |

No strategy automatically meets a target; validate actual service and data recovery times.
