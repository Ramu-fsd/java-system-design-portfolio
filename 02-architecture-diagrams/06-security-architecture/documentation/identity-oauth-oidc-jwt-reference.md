# Identity, OAuth 2.0, OIDC and JWT Reference

## Protocol roles
- OAuth 2.0 is an authorization framework.
- OpenID Connect adds an identity layer on top of OAuth 2.0.
- JWT is a token format; a JWT is not automatically safe merely because it is signed.

## Validation checklist
Validate signature against trusted keys, allowed algorithm, issuer, audience, expiry, not-before and relevant scopes/claims. Handle key rotation and unknown `kid` safely. Do not log raw tokens. Keep access tokens short-lived according to risk and architecture.

## Authorization
Authentication establishes who or what is making a request. Authorization decides whether that principal may perform this action on this resource in this context. Enforce tenant, object ownership, role/entitlement, transaction limits and separation-of-duties rules server-side.

## Browser versus machine identity
Browser applications normally use HTTPS and an OIDC authorization flow with tokens protected by an appropriate client architecture. mTLS client certificates are more suitable for managed machine clients and service-to-service trust, not a default requirement for every public browser.
