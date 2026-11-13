# Security Reference Architecture

Use layered controls: edge/WAF, identity, authorization, service identity, network segmentation, data protection, secrets/PKI, secure SDLC, audit and response. Browser users normally authenticate over HTTPS with tokens; mTLS is generally suited to managed clients and service-to-service trust, not arbitrary public browsers.
