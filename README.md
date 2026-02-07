# Warehouse web service
#### Client: Drug International Limited

# WMS Platform – Microservices Architecture

A **multi-module, hexagonal-architecture based Spring Boot platform** built with **Java 21**, designed to power a **Warehouse Management System (WMS)**.  
The platform follows **microservice principles** and includes a **Gateway**, **OAuth2 Authorization Server**, and multiple domain-driven services.


## Build Instructions

### Build a Specific Module


Use the following command to clean and build the **Authorization Server module**:

```bash
./gradlew clean :module-auth-as:build
```
### Project Structure
This project is organized as a **multi-module Gradle workspace** following **Hexagonal (Ports & Adapters) Architecture**.
```
wms-ws
├── gateway-service
│ ├── application
│ ├── domain
│ └── infrastructure
│
├── auth-server
│ ├── application
│ ├── domain
│ └── infrastructure
│
├── wms-core-service
| |── adapter
│ ├── application
│ ├── domain
│ └── infrastructure
│
├── common-library
│ ├── security
│ ├── logging
│ └── utilities

```

### Hexagonal Layers
- **Domain** – Business logic, aggregates, entities, value objects
- **Application** – Use cases, services, ports (interfaces)
- **Infrastructure** – Adapters (DB, REST, Messaging, Security)

Each microservice is **independently deployable** and communicates via **REST / async messaging**.

---

### Project contribution rules
To maintain code quality and consistency:

- Follow **Hexagonal Architecture** strictly
- No direct dependency from `domain` → `infrastructure`
- Business logic must live in the **domain layer**
- All external access goes through **ports & adapters**
- Write **unit tests** for domain logic
- Follow **clean code** and **SOLID principles**
- Avoid framework annotations in domain layer
- Use **Java 21 features** responsibly (records, sealed classes, etc.)

Before submitting a PR:
- Code must compile
- Tests must pass
- No formatting or lint issues
- PR description must clearly explain changes

---

## Technologies

### Core
- **Java 21**
- **Spring Boot**
- **Spring Cloud**
- **Spring Security**

### Architecture
- **Microservices**
- **Hexagonal (Ports & Adapters) Architecture**
- **Domain-Driven Design (DDD)**

### Security
- **OAuth2**
- **Authorization Server**
- **JWT**
- **API Gateway (Spring Cloud Gateway)**

### Persistence & Messaging
- JPA / Hibernate
- PostgreSQL (configurable)
- Redis (optional)
- Kafka / RabbitMQ (optional)

### DevOps & Tooling
- Gradle
- Docker
- Git
- Flyway
- OpenAPI / Swagger

---

### Git Rules
To keep the repository clean and maintainable:

### Branching Strategy
- `main` – production-ready code
- `develop` – integration branch
- `feature/*` – new features
- `bugfix/*` – bug fixes
- `hotfix/*` – urgent production fixes

### Commit Rules
- Use meaningful commit messages  
  **Example:** 
- One feature or fix per commit
- No direct commits to `main`

### Pull Requests
- Small and focused PRs
- Clear title and description
- Linked to task/issue when applicable
- At least one reviewer approval required

---

## Copyright

© 2026. ATI Limited All rights reserved.

This project and its source code are **proprietary** and intended for **internal or authorized use only**.  
Unauthorized copying, modification, distribution, or use of this software is strictly prohibited unless explicitly permitted by the owner.

---

## Contact

For questions, contributions, or architectural discussions, please contact the project maintainers.




