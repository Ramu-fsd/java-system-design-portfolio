# Case Study 06 — URL Shortener and High-Traffic API Platform

## 1. Problem statement

Design a service that converts long URLs into short links and redirects users. The system is read-heavy: redirect requests may greatly exceed link-creation requests.

Clarify custom aliases, expiration, analytics, authentication, abuse prevention, and whether links are public or private.

## 2. Functional requirements

- Create a short code for a validated destination URL.
- Redirect short codes to destination URLs.
- Support optional expiration and disable/delete behavior.
- Support custom aliases subject to uniqueness and policy.
- Record aggregate usage analytics.
- Prevent malicious URLs, spam, phishing, and automated abuse.

## 3. HLD

```mermaid
flowchart LR
    USER[Browser / Client] --> EDGE[CDN / WAF / Rate Limit]
    EDGE --> REDIRECT[Redirect Service]
    REDIRECT --> CACHE[(Redis Cache)]
    CACHE --> DB[(Short Link DB)]
    REDIRECT --> EVENTS[Click Event Stream]
    EVENTS --> ANALYTICS[Analytics Consumers]
    ANALYTICS --> ADB[(Analytics Store)]
    CREATOR[Create Link API] --> VALIDATE[Validation / Abuse Checks]
    VALIDATE --> DB
```

## 4. API sketch

- `POST /v1/links`
- `GET /{shortCode}` (redirect endpoint)
- `GET /v1/links/{shortCode}/analytics` (authorized owner access)
- `DELETE /v1/links/{shortCode}`

For redirects, define whether the service returns 301, 302, 307, or another status based on caching and method semantics. Most link shorteners redirect GET requests; document cache behavior and link-disable requirements.

## 5. Data model

`ShortLink(short_code, destination_url, owner_ref, created_at, expires_at, status, version)`

Use a unique constraint on `short_code`. Generate codes using a collision-resistant allocation strategy, or generate candidates and handle uniqueness conflicts safely. Do not rely on an unbounded assumption that collisions cannot occur.

## 6. Scaling

- Cache hot short-code lookups.
- Use CDN caching only when link revocation/expiration semantics permit it.
- Keep redirect path lightweight.
- Use asynchronous click events for analytics.
- Partition storage based on key distribution and operational needs.
- Protect cache/database from hot keys and cache stampedes.
- Apply rate limits to creation and redirect traffic.

## 7. Security and abuse controls

- Validate destination schemes and reject unsafe protocols.
- Use reputation checks and abuse reporting.
- Avoid server-side request forgery in URL preview/metadata features.
- Apply per-user and per-IP rate limits.
- Prevent enumeration where links are intended to be private.
- Protect analytics endpoints with authorization.
- Define takedown, expiration, and audit processes.

## 8. Failure scenarios

| Failure | Handling |
|---|---|
| Redis unavailable | Fall back to database with load-shedding and protection |
| Cache stampede | Request coalescing, TTL jitter, or controlled refresh |
| Analytics pipeline lag | Redirect path remains independent; events are buffered durably as designed |
| Hot short code | Cache and traffic controls; investigate abuse or viral traffic |
| Link disabled but cached | Use appropriate TTL/invalidation strategy based on revocation requirement |
| Code collision | Unique constraint and safe retry |

## 9. Interview prompts

1. How do you generate unique short codes at high scale?
2. How do you handle hot keys?
3. When is CDN caching unsafe for redirects?
4. How do you prevent SSRF and phishing abuse?
5. Why should analytics be asynchronous and isolated from redirect latency?
