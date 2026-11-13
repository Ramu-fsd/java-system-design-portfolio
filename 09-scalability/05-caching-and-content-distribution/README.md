# Caching and Content Distribution

## Purpose
Reduce repeated computation and origin load through layered caching and content delivery.

## Key design considerations
- Define cache-aside or other cache patterns, TTL, invalidation, and stale-read tolerance.
- Prevent cache stampedes and hot-key overload with coalescing, jitter, and partitioning.
- Use CDN/edge caching for suitable static assets and public cacheable responses.
- Keep sensitive or user-specific content private and set cache headers deliberately.

## Real-world scenario
Host a React static UI in S3 behind CloudFront while APIs remain behind the approved API ingress. Invalidate changed assets or use content-hashed filenames.

## Included material
Eight architecture and engineering documents, an editable Draw.io diagram, and a Mermaid flow.
