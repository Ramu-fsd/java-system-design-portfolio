# Integration Patterns

## Purpose
A practical reference for selecting, implementing and reviewing integration in enterprise systems.

## Pattern catalogue
- **Adapter**
- **Anti-Corruption Layer**
- **Message Translator**
- **Content-Based Router**
- **Canonical Data Model**
- **Aggregator**
- **Strangler Integration**

## Running case study
A bank integrates with legacy mainframe services and external payment networks. Adapters isolate protocol differences; an anti-corruption layer protects domain models; translators map external messages into canonical internal contracts. Keep the canonical model purposeful rather than forcing every domain into one giant schema.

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
