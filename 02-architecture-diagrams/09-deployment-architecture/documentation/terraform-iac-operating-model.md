# Terraform Infrastructure as Code Operating Model

## Repository and module design
Separate reusable modules from environment/root configurations. Pin Terraform and provider versions. Keep module interfaces small, document inputs/outputs and test changes.

## State management
Use a protected remote backend with encryption, access control, locking and versioning. Restrict state readers because state can contain sensitive values. Define backup and recovery.

## Pipeline workflow
Format, validate, lint, scan and policy-check; generate a plan; review the plan; obtain required approval; apply using scoped identity; record outputs and drift status.

## Safety
Avoid concurrent applies, manual console drift and broad administrator credentials. Do not commit `.tfstate`, plan files containing secrets, credentials or private keys. Treat Terraform state as sensitive even when values are marked sensitive.
