# Security Patterns

## Purpose
A practical reference for selecting, implementing and reviewing security in enterprise systems.

## Pattern catalogue
- **OAuth 2.0 and OpenID Connect**
- **Zero Trust**
- **Mutual TLS**
- **Defense in Depth**
- **Secrets and Certificate Rotation**
- **Least Privilege**
- **Token Exchange**

## Running case study
A browser authenticates using OIDC and sends an access token over HTTPS. Managed service-to-service calls can use mTLS with workload certificates. Vault or an approved secrets platform manages secrets and PKI lifecycle. Public browsers generally should not be expected to present enterprise client certificates.

## Contents
- `diagrams/` — editable Draw.io reference diagram
- `mermaid/` — text-based diagram source
- `documentation/` — overview, trade-offs, implementation guidance and ADR
- `examples/` — Java/Spring-oriented implementation sketch where applicable

## Review questions
1. What business capability or failure mode does the pattern address?
2. What consistency, latency, availability and operational trade-offs does it introduce?
3. What is the failure and recovery behavior?
4. How are security, observability, capacity and ownership handled?
5. What simpler alternative was considered?
