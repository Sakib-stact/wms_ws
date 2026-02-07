# Contributing Guidelines

Thank you for your interest in contributing to this project 
This document defines the rules, standards, and workflow for contributing to the **WMS Microservices Platform**.

Please read it carefully before submitting any code or documentation.

---

## Who Can Contribute

- Internal team members
- Approved external contributors
- Contributors must follow all guidelines defined in this document

Unauthorized or unreviewed contributions may be rejected.

---

## Project Philosophy

This project follows:
- **Microservices Architecture**
- **Hexagonal (Ports & Adapters) Architecture**
- **Domain-Driven Design (DDD)**
- **Security-first approach**

All contributions must respect these principles.

---

## Repository Structure

The project is a **multi-module Gradle workspace**.

- Each module represents a **single bounded context**
- Modules are independently deployable
- Shared logic must go into **module-common**

Do **not** introduce tight coupling between modules.

---

## Architecture Rules (Mandatory)

### Hexagonal Architecture Enforcement

- `domain` must not depend on:
    - Spring
    - JPA
    - Web
    - Infrastructure code
- `application` defines:
    - Use cases
    - Ports (interfaces)
- `infrastructure` implements:
    - Adapters (DB, REST, Security, Messaging)

Violations will result in PR rejection.

---

## Coding Standards

### Java
- Java **21** only
- Follow standard Java naming conventions
- Prefer immutability
- Use `record` where appropriate
- Avoid unnecessary Lombok magic

### Spring
- Constructor injection only
- No field injection
- No business logic in controllers
- Controllers must be thin

### Persistence
- JPA entities belong in **infrastructure**
- Repositories must implement **domain ports**
- No native queries unless strictly necessary

---

## Security Rules

- No secrets in code or config
- Use environment variables or Vault
- OAuth2 / JWT handling must go through shared security modules
- Never log sensitive data (tokens, passwords, PII)

---

## Testing Requirements

- Unit tests required for:
    - Domain logic
    - Application services
- Integration tests for:
    - REST APIs
    - Persistence adapters

Minimum expectations:
- New features → tests required
- Bug fixes → regression tests required

---

## Git Workflow

### Branch Naming


---

## Pull Request Rules

Before submitting a PR:

- Code builds successfully
- All tests pass
- No architectural violations
- No formatting issues
- PR description clearly explains:
    - What changed
    - Why it changed
    - Impacted modules

PRs must be reviewed and approved before merge.

---

## Database & Migrations

- All schema changes must use **Flyway / Liquibase**
- Never modify production tables manually
- Seed data must be idempotent
- DB vendor-specific SQL must be isolated

---

## Configuration Rules

- No hard-coded environment values
- Use profiles (`dev`, `test`, `prod`)
- Externalize all credentials
- Do not commit `.env` or secret files

---

## Documentation

- Update `README.md` if behavior changes
- Add JavaDoc for public APIs
- Architecture changes require documentation

---

## Reporting Issues

When reporting issues, include:
- Module name
- Environment
- Steps to reproduce
- Expected vs actual behavior
- Logs (sanitized)

---

## Code of Conduct

- Be respectful and professional
- No harassment or discrimination
- Constructive feedback only

Violations may result in removal of contribution privileges.

---

## License & Copyright

By contributing, you agree that:
- Your contributions become part of this project
- All contributions follow the project’s license terms
- You have the right to submit the contributed code

---

## Questions

For questions or clarifications:
- Contact the maintainers
- Open a discussion or issue (if permitted)

Thank you for contributing 

