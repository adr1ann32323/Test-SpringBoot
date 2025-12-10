# CoopCredit - Comprehensive Credit Application System

Professional credit application management system with hexagonal architecture, microservices, JWT security, and complete observability.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.8-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Docker](https://img.shields.io/badge/Docker-Ready-blue)
![Tests](https://img.shields.io/badge/Tests-18%2F18%20Passing-success)

---

## Project Structure

### Complete Architecture - Two Microservices

```
Test-SpringBoot/
│
├── springboot_exam/                                    # Main Backend Service (Port 8080)
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/springboot/springboot_exam/
│   │   │   │   ├── application/                        # Application Layer
│   │   │   │   │   └── service/                        # Use Case Services
│   │   │   │   │       └── CreditEvaluationService.java
│   │   │   │   ├── domain/                             # Domain Layer (Core)
│   │   │   │   │   ├── model/                          # Pure Domain Models
│   │   │   │   │   │   ├── Affiliate.java
│   │   │   │   │   │   ├── CreditApplication.java
│   │   │   │   │   │   ├── RiskEvaluation.java
│   │   │   │   │   │   └── User.java
│   │   │   │   │   ├── port/                           # Ports (Interfaces)
│   │   │   │   │   │   ├── in/                         # Input Ports (Use Cases)
│   │   │   │   │   │   │   └── EvaluateCreditApplicationUseCase.java
│   │   │   │   │   │   └── out/                        # Output Ports (Repositories)
│   │   │   │   │   │       ├── AffiliateRepositoryPort.java
│   │   │   │   │   │       ├── CreditApplicationRepositoryPort.java
│   │   │   │   │   │       ├── RiskCentralPort.java
│   │   │   │   │   │       └── RiskEvaluationRepositoryPort.java
│   │   │   │   │   └── exception/                      # Domain Exceptions
│   │   │   │   │       ├── BusinessRuleException.java
│   │   │   │   │       ├── DomainException.java
│   │   │   │   │       └── EntityNotFoundException.java
│   │   │   │   └── infrastructure/                     # Infrastructure Layer
│   │   │   │       ├── adapter/                        # Adapters
│   │   │   │       │   ├── in/rest/                    # REST Adapters (Controllers)
│   │   │   │       │   │   ├── controller/
│   │   │   │       │   │   │   ├── AffiliateController.java
│   │   │   │       │   │   │   ├── AuthController.java
│   │   │   │       │   │   │   └── CreditApplicationController.java
│   │   │   │       │   │   ├── dto/
│   │   │   │       │   │   └── mapper/
│   │   │   │       │   └── out/                        # Output Adapters
│   │   │   │       │       ├── persistence/            # JPA Adapter
│   │   │   │       │       │   ├── entity/
│   │   │   │       │       │   ├── repository/
│   │   │   │       │       │   ├── adapter/
│   │   │   │       │       │   └── mapper/
│   │   │   │       │       └── external/               # External Clients
│   │   │   │       │           ├── client/
│   │   │   │       │           │   └── RiskCentralRestClient.java
│   │   │   │       │           └── dto/
│   │   │   │       ├── config/                         # Configuration
│   │   │   │       │   ├── OpenApiConfig.java
│   │   │   │       │   └── RestTemplateConfig.java
│   │   │   │       ├── security/                       # JWT Security
│   │   │   │       │   ├── config/
│   │   │   │       │   │   └── SecurityConfig.java
│   │   │   │       │   ├── filter/
│   │   │   │       │   │   └── JwtAuthenticationFilter.java
│   │   │   │       │   └── service/
│   │   │   │       │       ├── JwtService.java
│   │   │   │       │       └── UserDetailsServiceImpl.java
│   │   │   │       └── exception/                      # Global Exception Handler
│   │   │   │           └── GlobalExceptionHandler.java
│   │   │   └── resources/
│   │   │       ├── application.properties              # Main Configuration
│   │   │       └── db/migration/                       # Flyway Migrations
│   │   │           ├── V1__create_schema.sql
│   │   │           ├── V2__create_foreign_keys.sql
│   │   │           └── V3__insert_initial_data.sql
│   │   └── test/                                       # Tests (18 tests)
│   │       ├── java/.../application/service/
│   │       │   └── CreditEvaluationServiceTest.java
│   │       ├── java/.../infrastructure/
│   │       │   ├── adapter/in/rest/
│   │       │   │   └── AuthControllerIntegrationTest.java
│   │       │   └── adapter/out/persistence/
│   │       │       └── AffiliateRepositoryIntegrationTest.java
│   │       └── resources/
│   │           └── application-test.properties
│   ├── target/                                         # Build output
│   ├── Dockerfile                                      # Multi-stage Docker build
│   ├── pom.xml                                         # Maven dependencies
│   └── README.md                                       # This file
│
├── risk-central-mock-service/                          # Risk Mock Service (Port 8081)
│   ├── src/
│   │   └── main/
│   │       ├── java/com/riskmock/
│   │       │   ├── controller/
│   │       │   │   ├── HealthController.java
│   │       │   │   └── RiskEvaluationController.java
│   │       │   ├── model/
│   │       │   │   ├── RiskEvaluationRequest.java
│   │       │   │   └── RiskEvaluationResponse.java
│   │       │   └── service/
│   │       │       └── RiskEvaluationService.java
│   │       └── resources/
│   │           └── application.properties
│   ├── Dockerfile
│   └── pom.xml
│
├── coopcredit-frontend/                                # React Frontend (Port 5173)
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── README.md
│
├── docker-compose.yml                                  # Docker Compose (Internal DB)
├── docker-compose-external-db.yml                      # Docker Compose (External DB)
└── CoopCredit_Postman_Collection.json                  # API Collection
```

---

## Table of Contents

- [Description](#description)
- [Architecture](#architecture)
- [Technologies](#technologies)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Local Execution](#local-execution)
- [Docker Execution](#docker-execution)
- [API Endpoints](#api-endpoints)
- [Roles and Permissions](#roles-and-permissions)
- [User Registration](#user-registration)
- [Testing](#testing)
- [Observability](#observability)
- [Diagrams](#diagrams)
- [Project Structure Details](#project-structure-details)
- [Configuration](#configuration)
- [Troubleshooting](#troubleshooting)

---

## Description

CoopCredit is a comprehensive system that manages the complete process of credit applications and evaluation for a credit union. The system replaces manual processes with an automated, secure, and scalable solution.

### Problem it solves
- Inconsistencies in credit histories
- Errors in application approvals
- Lack of traceability
- Delays in credit studies
- Absence of secure authentication

### Solution
Modular system with hexagonal architecture that automates the entire credit evaluation flow by integrating external risk services.

---

## Architecture

### Hexagonal Architecture

```mermaid
graph TB
    subgraph "Domain Layer (Core)"
        D[Domain Models<br/>Affiliate, CreditApplication<br/>RiskEvaluation]
        UC[Use Cases<br/>EvaluateCreditApplication]
        PI[Input Ports]
        PO[Output Ports]
    end
    
    subgraph "Adapters (Infrastructure)"
        REST[REST Controllers<br/>AuthController<br/>AffiliateController<br/>ApplicationController]
        JPA[JPA Repositories<br/>Persistence Adapters]
        EXT[External Client<br/>Risk Central Client]
    end
    
    subgraph "External"
        DB[(MySQL Database)]
        RISK[Risk Central<br/>Mock Service]
    end
    
    REST --> PI
    PI --> UC
    UC --> PO
    PO --> JPA
    PO --> EXT
    JPA --> DB
    EXT --> RISK
    
    style D fill:#e1f5ff
    style UC fill:#b3e5fc
    style REST fill:#fff9c4
    style JPA fill:#fff9c4
    style EXT fill:#fff9c4
```

### Microservices Architecture

```mermaid
graph LR
    FE[React Frontend<br/>:5173]
    API[Credit Application Service<br/>:8080]
    RISK[Risk Central Mock<br/>:8081]
    DB[(MySQL<br/>Database)]
    
    FE -->|HTTP/REST + JWT| API
    API -->|HTTP/REST| RISK
    API -->|JPA/Hibernate| DB
    
    style FE fill:#61dafb
    style API fill:#6db33f
    style RISK fill:#ffa726
    style DB fill:#00758f
```

---

## Technologies

### Backend
- **Java 21** - Programming language
- **Spring Boot 3.5.8** - Main framework
- **Spring Security + JWT** - Authentication and authorization
- **Spring Data JPA + Hibernate** - Persistence
- **MySQL 8.0** - Database
- **Flyway** - Database migrations
- **MapStruct 1.5.5** - Object mapping
- **Lombok** - Boilerplate reduction
- **SpringDoc OpenAPI** - API documentation (Swagger)
- **Micrometer + Actuator** - Metrics and observability

### Testing
- **JUnit 5** - Testing framework
- **Mockito** - Mocks and stubs
- **Spring Boot Test** - Integration tests
- **Testcontainers** - Docker container tests
- **MockMvc** - REST endpoint tests

### DevOps
- **Docker** - Containerization
- **Docker Compose** - Container orchestration
- **Maven** - Dependency management

---

## Features

### 1. Affiliate Management
- Affiliate registration with validations
- Complete CRUD operations
- Unique document validation
- States: ACTIVE / INACTIVE
- Seniority control

### 2. Credit Application Management
- Application creation
- States: PENDING, APPROVED, REJECTED
- Affiliate association
- Business validations

### 3. Automated Evaluation
- Active affiliate validation
- Minimum seniority validation (6 months)
- External risk service integration
- Maximum amount validation (salary × 10)
- Payment to income ratio validation (max 40%)
- Automatic decision (APPROVED/REJECTED)

### 4. Security
- Stateless JWT authentication
- Roles: ADMIN, ANALYST, AFFILIATE
- Role-protected endpoints
- BCrypt password encryption
- CORS configured for frontend

### 5. Validations and Errors
- Bean Validation in DTOs
- Cross-business validations
- Global error handling (@ControllerAdvice)
- RFC 7807 format (ProblemDetail)
- Structured logging

### 6. Observability
- Actuator endpoints
- Health checks
- Metrics with Micrometer
- Prometheus format
- Structured logs

---

## Prerequisites

### For local execution
- Java 21 or higher
- Maven 3.8+
- MySQL 8.0
- Node.js 18+ (for frontend)

### For Docker execution
- Docker 20.10+
- Docker Compose 2.0+

---

## Installation

### 1. Clone the repository

```bash
git clone https://github.com/your-user/coopcredit.git
cd coopcredit/springboot_exam
```

### 2. Configure database

Option A: **Local database**

```bash
# Create database
mysql -u root -p
CREATE DATABASE springboot;
EXIT;
```

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/springboot
spring.datasource.username=root
spring.datasource.password=your_password
```

Option B: **Use Docker Compose** (recommended - see Docker section)

### 3. Install dependencies

```bash
./mvnw clean install
```

---

## Local Execution

### Start Backend (Credit Application Service)

```bash
cd springboot_exam
./mvnw spring-boot:run
```

Service available at: `http://localhost:8080`

### Start Risk Central Mock Service

```bash
cd risk-central-mock-service
../springboot_exam/mvnw spring-boot:run
```

Service available at: `http://localhost:8081`

### Start Frontend

```bash
cd coopcredit-frontend
npm install
npm run dev
```

Frontend available at: `http://localhost:5173`

---

## Docker Execution

### Option 1: With external database

```bash
# At project root (where docker-compose-external-db.yml is located)
docker-compose -f docker-compose-external-db.yml up --build
```

### Option 2: With internal database (MySQL in container)

```bash
docker-compose up --build
```

### Available services
- **Credit Application Service:** http://localhost:8080
- **Risk Central Mock:** http://localhost:8081
- **React Frontend:** http://localhost:5173 (run separately)
- **MySQL:** localhost:3306 (only in docker-compose.yml)

### Stop services

```bash
docker-compose down
```

---

## API Endpoints

### Authentication

| Method | Endpoint | Description | Public |
|--------|----------|-------------|---------|
| POST | `/auth/register` | Register new user | Yes |
| POST | `/auth/login` | Login and get JWT | Yes |

### Affiliates

| Method | Endpoint | Description | Roles |
|--------|----------|-------------|-------|
| GET | `/api/affiliates` | List all affiliates | AFFILIATE, ANALYST, ADMIN |
| GET | `/api/affiliates/{id}` | Get affiliate by ID | AFFILIATE, ANALYST, ADMIN |
| GET | `/api/affiliates/document/{doc}` | Search by document | AFFILIATE, ANALYST, ADMIN |
| POST | `/api/affiliates` | Create new affiliate | ANALYST, ADMIN |
| PUT | `/api/affiliates/{id}` | Update affiliate | ANALYST, ADMIN |

### Credit Applications

| Method | Endpoint | Description | Roles |
|--------|----------|-------------|-------|
| GET | `/api/applications` | List all applications | AFFILIATE, ANALYST, ADMIN |
| GET | `/api/applications/{id}` | Get application by ID | AFFILIATE, ANALYST, ADMIN |
| GET | `/api/applications/pending` | List pending applications | ANALYST, ADMIN |
| GET | `/api/applications/affiliate/{id}` | Applications of an affiliate | AFFILIATE, ANALYST, ADMIN |
| POST | `/api/applications` | Create new application | AFFILIATE, ANALYST, ADMIN |
| POST | `/api/applications/{id}/evaluate` | Evaluate application | ANALYST, ADMIN |

### Observability

| Method | Endpoint | Description | Public |
|--------|----------|-------------|---------|
| GET | `/actuator/health` | Service status | Yes |
| GET | `/actuator/info` | Application information | Yes |
| GET | `/actuator/metrics` | Available metrics | Yes |
| GET | `/actuator/prometheus` | Prometheus format metrics | Yes |

### Documentation

- **Swagger UI:** http://localhost:8080/swagger-ui/index.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs

---

## Roles and Permissions

### ROLE_ADMIN
- Full system access
- Affiliate management
- Application management
- Application evaluation

### ROLE_ANALYST
- View affiliates
- View all applications
- **Evaluate pending applications**
- Create applications

### ROLE_AFFILIATE
- View their own applications
- Create applications
- Cannot evaluate

---

## User Registration

### How to Register a New User

Users can be registered via the `/auth/register` endpoint:

**Using curl:**
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newuser",
    "password": "securepass123",
    "email": "newuser@example.com",
    "roles": ["ROLE_ANALYST"]
  }'
```

**Using the Frontend:**
1. Go to http://localhost:5173
2. Click "Sign Up"
3. Fill in the registration form
4. Select a role from the dropdown:
   - **AFFILIATE** - For credit applicants
   - **ANALYST** - For credit analysts
   - **ADMIN** - For system administrators
5. Click "Sign Up"

**Using Swagger UI:**
1. Go to http://localhost:8080/swagger-ui/index.html
2. Expand "Auth Controller"
3. Click on "POST /auth/register"
4. Click "Try it out"
5. Fill in the request body:
```json
{
  "username": "analyst1",
  "password": "analyst123",
  "email": "analyst1@coopcredit.com",
  "roles": ["ROLE_ANALYST"]
}
```
6. Click "Execute"

### Available Roles

When registering, you can assign one or more of these roles:

| Role | Description | Typical Use |
|------|-------------|-------------|
| `ROLE_AFFILIATE` | Credit applicant | End users requesting credit |
| `ROLE_ANALYST` | Credit analyst | Staff evaluating applications |
| `ROLE_ADMIN` | System administrator | Full access to all features |

### Initial Data

The system comes with pre-loaded test users via Flyway migration (V3). You can use these or create new ones:

- **Admin user** - Username: `admin`
- **Analyst user** - Username: `analyst`
- **Affiliate user** - Username: `adrian.arboleda`

**Note:** For security reasons, change these passwords in production or create new users.

---

## Testing

### Run all tests

```bash
./mvnw test
```

### Run specific tests

```bash
# Unit tests for evaluation service
./mvnw test -Dtest=CreditEvaluationServiceTest

# Integration tests for authentication
./mvnw test -Dtest=AuthControllerIntegrationTest

# Tests with Testcontainers
./mvnw test -Dtest=AffiliateRepositoryIntegrationTest
```

### Test coverage

- **Unit Tests:** 8 tests (business logic)
- **Integration Tests:** 5 tests (REST endpoints)
- **Testcontainers Tests:** 4 tests (persistence)
- **Context Tests:** 1 test (Spring Boot)

**Total: 18 tests - 100% passing**

---

## Observability

### Health Check

```bash
curl http://localhost:8080/actuator/health
```

Response:
```json
{
  "status": "UP"
}
```

### Metrics

```bash
# List all available metrics
curl http://localhost:8080/actuator/metrics

# Specific metric
curl http://localhost:8080/actuator/metrics/http.server.requests
```

### Application information

```bash
curl http://localhost:8080/actuator/info
```

---

## Diagrams

### Use Case Diagram

```mermaid
graph TD
    Admin[Admin]
    Analyst[Analyst]
    Affiliate[Affiliate]
    
    UC1[Register User]
    UC2[Login]
    UC3[Manage Affiliates]
    UC4[Create Application]
    UC5[View Applications]
    UC6[Evaluate Application]
    
    Admin --> UC3
    Admin --> UC6
    Analyst --> UC6
    Analyst --> UC5
    Affiliate --> UC4
    Affiliate --> UC5
    Admin -.-> UC1
    Admin --> UC2
    Analyst --> UC2
    Affiliate --> UC2
    
    UC6 --> RiskService[Risk Central Service]
    
    style Admin fill:#ff6b6b
    style Analyst fill:#4ecdc4
    style Affiliate fill:#95e1d3
    style UC6 fill:#ffe66d
    style RiskService fill:#ffa726
```

### Entity Diagram (JPA)

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : has
    USERS ||--o| AFFILIATES : "can be"
    AFFILIATES ||--o{ CREDIT_APPLICATIONS : requests
    CREDIT_APPLICATIONS ||--|| RISK_EVALUATIONS : has
    
    USERS {
        bigint id PK
        string username UK
        string password
        string email
        boolean enabled
        bigint affiliate_id FK
    }
    
    USER_ROLES {
        bigint user_id FK
        string role
    }
    
    AFFILIATES {
        bigint id PK
        string document UK
        string name
        decimal salary
        date affiliation_date
        string status
    }
    
    CREDIT_APPLICATIONS {
        bigint id PK
        bigint affiliate_id FK
        decimal requested_amount
        int term
        decimal proposed_rate
        date application_date
        string status
    }
    
    RISK_EVALUATIONS {
        bigint id PK
        bigint credit_application_id FK
        string document
        int score
        string risk_level
        text detail
    }
```

### Credit Evaluation Flow

```mermaid
sequenceDiagram
    participant A as Analyst
    participant API as Credit Service
    participant UC as EvaluateUseCase
    participant RC as Risk Central
    participant DB as Database
    
    A->>API: POST /api/applications/1/evaluate
    API->>UC: evaluateApplication(1)
    
    UC->>DB: Load Application
    DB-->>UC: Application + Affiliate
    
    UC->>UC: Validate Affiliate Status
    UC->>UC: Validate Seniority (>= 6 months)
    
    UC->>RC: POST /risk-evaluation
    RC-->>UC: {score: 642, level: MEDIUM}
    
    UC->>UC: Validate Max Amount (salary × 10)
    UC->>UC: Validate Payment/Income Ratio (<= 40%)
    
    alt All validations pass
        UC->>UC: APPROVE Application
        UC->>DB: Save Application + RiskEvaluation
        DB-->>UC: Saved
        UC-->>API: Application APPROVED
        API-->>A: 200 OK (APPROVED)
    else Any validation fails
        UC->>UC: REJECT Application
        UC->>DB: Save Application + RiskEvaluation
        DB-->>UC: Saved
        UC-->>API: Application REJECTED
        API-->>A: 200 OK (REJECTED + reason)
    end
```

---

## Project Structure Details

### Main Backend Service Structure

```
springboot_exam/
├── src/main/java/com/springboot/springboot_exam/
│   ├── application/              # Application layer
│   │   └── service/              # Services (use cases)
│   ├── domain/                   # Domain layer (core)
│   │   ├── model/                # Pure domain models
│   │   ├── port/                 # Ports (interfaces)
│   │   │   ├── in/               # Input ports (use cases)
│   │   │   └── out/              # Output ports (repositories)
│   │   └── exception/            # Domain exceptions
│   └── infrastructure/           # Infrastructure layer
│       ├── adapter/              # Adapters
│       │   ├── in/rest/          # REST adapters (controllers)
│       │   └── out/              # Output adapters
│       │       ├── persistence/  # JPA adapter
│       │       └── external/     # External clients
│       ├── config/               # Configurations
│       └── security/             # JWT security
└── src/main/resources/
    ├── application.properties    # Main configuration
    └── db/migration/             # Flyway migrations
```

---

## Configuration

### Main Environment Variables

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/springboot
spring.datasource.username=root
spring.datasource.password=your_password

# JWT
jwt.secret=your-secret-key-here
jwt.expiration=86400000

# Risk Central Service
risk-central.url=http://localhost:8081/risk-evaluation

# Actuator
management.endpoints.web.exposure.include=health,info,metrics,prometheus
```

---

## Troubleshooting

### Error: "Bad credentials" when logging in
- Verify that passwords in the database are correctly encrypted with BCrypt
- Flyway migrations must execute correctly

### Error: "Could not connect to Risk Central"
- Ensure Risk Central Mock Service is running on port 8081
- Verify `risk-central.url` configuration in application.properties

### Error: Flyway validation failed
- Run: `./mvnw flyway:repair`
- Or delete and recreate the database

### Tests fail with Testcontainers
- Ensure Docker is running
- Verify user has Docker permissions

---

## Database Migrations

Migrations are executed automatically with Flyway when starting the application:

- **V1__create_schema.sql** - Creates all tables
- **V2__create_foreign_keys.sql** - Creates relationships and constraints
- **V3__insert_initial_data.sql** - Inserts users and test data

---

## Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## License

This project is part of an educational exercise for RIWI - Module 6.1 Spring Boot.

---

## Author

Adrian Arboleda
- Email: adr1ann32323@gmail.com
- GitHub: https://github.com/adr1ann32323
- Clan: Berners Lee
---

## Support

For questions or issues:
- Review Swagger documentation: http://localhost:8080/swagger-ui/index.html
- Check application logs
- Run tests to validate functionality

---
## images example

### login page
![login page](./../images/login.png)

### Details page
![Dashboard page](./../images/details.png)

### Application Creation page
![Application Creation page](./../images/newApplication.png)

### swagger documentation
![swagger documentation](./../images/swagger.png)


