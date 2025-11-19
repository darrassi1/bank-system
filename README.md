# Bank Account Management System

## Overview
A robust banking application using hexagonal architecture and Domain-Driven Design (DDD). Supports user/account management, transactions, user blocking, PDF statement export, and dual persistence (PostgreSQL + MongoDB).

## Features
- User & Bank Account Registration
- Role and Permission Management
- User Blocking/Unblocking
- Local and Forex Transactions
- Transaction Logging in MongoDB (AOP)
- Account Statement PDF Export
- RESTful API (Spring Boot)

## Architecture
- **Hexagonal (Ports & Adapters):**
  - Domain: Core business logic and models
  - Application: Use-case services and ports
  - Adapters: JPA (PostgreSQL), MongoDB, Web (REST)
  - AOP: Custom annotation for transaction logging
- **DDD:** Aggregates, value objects, repositories, services

## Technologies
- Java 17, Spring Boot
- PostgreSQL (JPA)
- MongoDB (Spring Data)
- Spring AOP
- PDFBox (PDF export)
- Lombok, MapStruct (optional)

## Setup
1. **Configure Databases:**
   - Set PostgreSQL and MongoDB connection details in `src/main/resources/application.properties`:
     ```properties
     spring.datasource.url=jdbc:postgresql://localhost:5432/bankdb
     spring.datasource.username=youruser
     spring.datasource.password=yourpass
     spring.data.mongodb.uri=mongodb://localhost:27017/bankdb
     ```
2. **Build & Run:**
   ```shell
   mvn clean install
   mvn spring-boot:run
   ```
3. **API Endpoints:**
   - `POST /api/users` — Register user
   - `POST /api/users/{id}/block` — Block user
   - `POST /api/users/{id}/unblock` — Unblock user
   - `GET /api/users/{id}` — Get user
   - `POST /api/accounts` — Create account
   - `GET /api/accounts/{id}` — Get account
   - `GET /api/accounts/user/{userId}` — Get accounts by user
   - `POST /api/transactions/local` — Local transaction
   - `POST /api/transactions/forex` — Forex transaction
   - `GET /api/statements/pdf/{accountId}` — Download statement PDF

## Testing
- Run unit and integration tests:
  ```shell
  mvn test
  ```

## UML Diagrams
- See `docs/uml/README.md` for class and sequence diagrams.

## Extensibility
- Add new adapters, services, or domain logic by following hexagonal and DDD principles.
- Use the provided ports for easy integration.

## Logging & AOP
- All transactions are logged to MongoDB using the `@LogTransaction` annotation and AOP aspect.

## License
MIT
