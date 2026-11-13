# ROSA on AWS Reference Deployment

Reference Java services run on ROSA/OpenShift on AWS, not EKS. Typical controls include private cluster networking, approved ingress, network policies, workload identity/service accounts, resource quotas, HPA, secrets integration, image scanning and controlled Jenkins promotion.

Use S3 + CloudFront for static front-end delivery where appropriate. ALB, API Gateway, Route 53 and enterprise DNS such as Infoblox have distinct responsibilities; select and document the actual DNS delegation and traffic path rather than combining them by assumption.
