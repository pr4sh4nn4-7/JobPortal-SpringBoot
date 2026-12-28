## ⚠️ Security Notice – Development Configuration Only

**IMPORTANT:** The credentials, environment variables, and configuration values provided in the Docker Compose YAML files and application configuration files are intended exclusively for local development and testing purposes.

They are included to simplify local environment setup and demonstrate the required service configurations.

### Security Considerations

- **Default Credentials:** Values such as database usernames, passwords, and service configurations are placeholders for development environments only.
- **No Production Usage:** These configurations are not designed, audited, or approved for production deployment.
- **Secrets Management:** Production credentials, JWT signing keys, private keys, and other sensitive configuration values must never be hardcoded or committed to version control.
- **Environment Isolation:** Use separate configurations and credentials for development, staging, and production environments.
- **Secure Deployment:** Production deployments should use a dedicated secrets management solution, restricted network access, strong authentication, and appropriately secured infrastructure.

### Production Deployment Warning

Do not deploy the application using the default YAML configurations or development credentials.

Before deploying to any production environment, replace all development configuration values with securely managed production-specific settings and review the application's security configuration.

**The repository's sample configuration is provided for demonstration and local development purposes only.**
