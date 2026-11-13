# Network Segmentation and mTLS

## Segmentation
Define zones for internet edge, shared services, application workloads, data services, management and observability. Restrict east-west traffic by explicit service dependencies. Define egress policy and DNS resolution paths.

## mTLS
mTLS authenticates both ends of a TLS connection using certificates. It can provide strong workload identity when certificate issuance, trust distribution, renewal and revocation are automated.

## Design checklist
- Which paths require mTLS and why?
- Which CA issues certificates and how are trust bundles distributed?
- How are SANs and identities mapped to authorization policy?
- What happens during CA rotation or certificate expiry?
- How is revocation propagated and tested?
- Where does TLS terminate, and which hops are re-encrypted?

mTLS does not replace application authorization or user authentication.
