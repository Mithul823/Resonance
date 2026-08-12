# Secret Management and Configuration

Resonance does not store private credentials or API secrets in the repository.

## Rules
- `local.properties` and any machine-specific files MUST remain excluded from Git.
- OAuth client secrets, API keys, and production credentials MUST never be committed.
- Secure token storage will be implemented using platform-supported secure mechanisms when required.
- Any environment-specific configuration MUST be documented and loaded from local configuration files or secure platform stores.

## Repository safeguards
- `.gitignore` includes `local.properties`, build artifacts, and IDE metadata.
- The project uses no embedded private keys in source control.

## Future work
- Add a secret-loading adapter for secure build-time configuration once provider integrations are implemented.
