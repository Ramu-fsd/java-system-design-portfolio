# Case Study 05 — Notification Platform

## 1. Problem statement

Design a reusable platform that sends transactional and optional informational notifications through email, SMS, push, or other approved channels. It should support templates, customer preferences, provider routing, retries, delivery tracking, and operational controls.

## 2. Functional requirements

- Accept notification requests from internal services.
- Validate event type, recipient reference, template, and locale.
- Resolve customer preferences and consent.
- Render approved templates.
- Route to a provider/channel.
- Retry transient failures with bounded backoff.
- Track accepted, sent, delivered, bounced, failed, or unknown states where provider signals exist.
- Support deduplication, rate limits, and delivery analytics.

## 3. HLD

```mermaid
flowchart LR
    SVC[Domain Services] --> API[Notification API]
    API --> DB[(Notification DB)]
    API --> OUTBOX[Outbox]
    OUTBOX --> K[Kafka]
    K --> PREF[Preference / Consent]
    K --> ROUTER[Channel Router]
    ROUTER --> EMAIL[Email Adapter]
    ROUTER --> SMS[SMS Adapter]
    ROUTER --> PUSH[Push Adapter]
    EMAIL --> EP[Email Provider]
    SMS --> SP[SMS Provider]
    PUSH --> PP[Push Provider]
    EP --> STATUS[Delivery Status Events]
    SP --> STATUS
    PP --> STATUS
    STATUS --> DB
```

## 4. API and event sketch

Internal API: `POST /v1/notifications`

Example event fields:
- `notificationId`
- `businessReference`
- `eventType`
- `recipientReference`
- `templateId`
- `locale`
- `channelPolicy`
- `createdAt`

Avoid sending unnecessary personal data in events. Prefer opaque references resolved through approved services.

## 5. Delivery state model

Possible states:
`REQUESTED → VALIDATED → QUEUED → DISPATCHED → DELIVERED`

Other states:
`SUPPRESSED`, `RETRY_PENDING`, `BOUNCED`, `FAILED`, `UNKNOWN`.

Provider acceptance is not equivalent to delivery. Define state semantics based on actual provider callbacks and available evidence.

## 6. Reliability design

- Use durable queueing and idempotent notification creation.
- Apply bounded retries with exponential backoff and jitter.
- Move poison messages to a dead-letter queue with replay controls.
- Respect provider rate limits and circuit-breaker state.
- Use deduplication keys tied to business event and notification purpose.
- Avoid duplicate customer messages during event replay.
- Define fallback provider behavior carefully; fallback can also create duplicate delivery if the first provider outcome is unknown.

## 7. Preferences, security, and privacy

- Enforce consent, opt-out, quiet hours, and channel preferences as required by policy.
- Separate mandatory transactional notices from optional marketing communications.
- Protect recipient information and template variables.
- Prevent template injection and unsafe links.
- Restrict access to delivery logs and message content.
- Apply retention and deletion policies.

## 8. Scaling and observability

- Partition queues by an appropriate bounded key where ordering is needed.
- Scale workers according to queue depth, oldest-message age, and provider throughput.
- Monitor accepted, dispatched, delivered, bounced, failed, retry, and DLQ rates.
- Track provider latency and quota utilization.
- Alert on oldest queued notification age and sustained delivery failure.
- Ensure notification degradation does not block the primary financial transaction.

## 9. Interview prompts

1. How do you prevent duplicate notifications?
2. What is the difference between provider acceptance and delivery?
3. How do you design retries without causing message storms?
4. How do consent and preference changes affect queued notifications?
5. How do you prevent a notification outage from impacting payment processing?
