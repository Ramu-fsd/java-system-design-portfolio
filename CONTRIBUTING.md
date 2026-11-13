# Contributing

Thank you for exploring **Java System Design Portfolio**.

This repository is organized as a progressive learning portfolio covering system design fundamentals, architecture diagrams, architecture patterns, design patterns, high-level design, low-level design, non-functional requirements, performance, and scalability.

## Contribution principles

- Prefer practical enterprise scenarios, especially banking, payments, fraud detection, KYC, lending, insurance, healthcare, e-commerce, logistics, and telecom.
- Explain the problem before presenting an architecture or implementation.
- Document assumptions, constraints, trade-offs, and alternatives.
- Use clear and consistent diagrams with labeled components and data flows.
- Keep examples focused and avoid duplicating the same concept across folders.
- Use Java 21 for Java implementation examples unless a module documents a different requirement.
- Do not include real customer data, credentials, private keys, or confidential company architecture.

## Suggested documentation structure

Adapt this structure to each topic:

```text
topic-name/
├── README.md
├── problem-statement.md
├── requirements.md
├── architecture/
├── diagrams/
├── trade-offs.md
└── examples/
```

Not every topic needs every file. Keep the structure proportional to the subject.

## Before submitting changes

1. Read the README in the affected folder.
2. Check whether the topic already exists elsewhere in the repository.
3. Validate diagrams and links.
4. Include functional and non-functional requirements where relevant.
5. Explain important design decisions and trade-offs.
6. Check that no generated files, secrets, or private information are staged.

## Commit message convention

Use a concise type prefix and descriptive message:

- `feat:` add a new design topic or example
- `docs:` add or update explanations and diagrams
- `fix:` correct an error
- `refactor:` reorganize material without changing its meaning
- `test:` add or update validation examples
- `chore:` perform repository maintenance

Examples:

```text
docs: add payment system high-level design
feat: add rate limiter low-level design
docs: explain database sharding trade-offs
```
