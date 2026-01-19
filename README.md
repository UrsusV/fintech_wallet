# Fintech Wallet API

A production-grade fintech wallet API built with **Spring Boot 3.4**, **Java 25**, and **PostgreSQL 17** following **Hexagonal Architecture** principles.

##  Project Overview

This is a learning-focused project designed to build a secure, scalable fintech wallet system from the ground up. The goal is to master Spring Boot while implementing real-world production practices, clean architecture patterns, and modern Java features.

### Key Features (Planned)

-  **Wallet Management**: Create and manage digital wallets
-  **Money Transfers**: Secure peer-to-peer transfers with ACID compliance
-  **Transaction History**: Complete audit trail of all financial operations
-  **JWT Authentication**: Stateless security with Spring Security 7.x
-  **Role-Based Access**: Method-level security for wallet operations
-  **Virtual Threads**: High-performance concurrent request handling (Java 25)
-  **Database Migrations**: Flyway-managed PostgreSQL schema
-  **Health Monitoring**: Spring Boot Actuator for observability
-  **Containerization**: Multi-stage Docker builds for production deployment

##  Architecture

### Hexagonal Architecture (Ports & Adapters)

```
┌─────────────────────────────────────────────────────────┐
│                    Adapters (Infrastructure)            │
│  ┌──────────────┐              ┌──────────────────┐   │
│  │  REST API    │              │  PostgreSQL JPA  │   │
│  │ (Inbound)    │              │   (Outbound)     │   │
│  └──────┬───────┘              └─────────┬────────┘   │
│         │                                 │            │
│         └────────► Ports (Interfaces) ◄──┘            │
│                           │                            │
│         ┌─────────────────▼────────────────┐          │
│         │   Application Layer (Use Cases)  │          │
│         │      - TransferService           │          │
│         └─────────────────┬────────────────┘          │
│                           │                            │
│         ┌─────────────────▼────────────────┐          │
│         │      Domain Layer (Core)         │          │
│         │   - Wallet, Transaction          │          │
│         │   - Business Rules & Logic       │          │
│         │   - NO Framework Dependencies    │          │
│         └──────────────────────────────────┘          │
└─────────────────────────────────────────────────────────┘
```

### Package Structure

```
com.fintech/
├── domain/                      # Pure business logic (no Spring/JPA)
│   ├── model/
│   │   ├── Wallet.java         # Wallet entity with business rules
│   │   ├── Transaction.java    # Transaction entity (audit trail)
│   │   ├── TransactionType.java
│   │   └── TransactionStatus.java
│   └── exception/
│       ├── WalletNotFoundException.java
│       └── InvalidTransactionException.java
│
├── application/                 # Use case orchestration
│   └── service/
│       └── TransferService.java
│
├── port/                        # Interfaces (contracts)
│   ├── inbound/                # API interfaces (future)
│   └── outbound/               # Repository interfaces
│       ├── WalletRepository.java
│       └── TransactionRepository.java
│
└── adapter/                     # Infrastructure implementations (Day 2+)
    ├── inbound/                # REST controllers
    │   └── api/
    └── outbound/               # Database adapters
        └── persistence/
```

##  Technology Stack

| Category | Technology | Version | Purpose |
|----------|-----------|---------|---------|
| **Language** | Java | 25 | Latest features (Records, Pattern Matching, Virtual Threads) |
| **Framework** | Spring Boot | 3.4.1 | Application framework |
| **Security** | Spring Security | 7.x | JWT authentication & authorization |
| **Database** | PostgreSQL | 17 | Primary data store |
| **ORM** | Spring Data JPA | 3.4.x | Database access |
| **Migration** | Flyway | Latest | Schema version control |
| **Build Tool** | Maven | 3.9+ | Dependency management |
| **Monitoring** | Spring Actuator | 3.4.x | Health checks & metrics |
| **Testing** | Testcontainers | 1.20.1 | Integration tests with real DB |
| **Container** | Docker | 29+ | Application packaging |

##  Getting Started

### Prerequisites

-  **Java 25** - [Download](https://jdk.java.net/25/)
-  **PostgreSQL 17** - [Download](https://www.postgresql.org/download/)
-  **Maven 3.9+** - [Install](https://maven.apache.org/install.html)
-  **Docker 29+** (Optional) - [Install](https://docs.docker.com/get-docker/)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd fintech_wallet
   ```

2. **Install dependencies**
   ```bash
   mvn dependency:resolve
   ```

3. **Configure database**
   ```bash
   # Create database
   createdb fintech_wallet

   # Update src/main/resources/application.yml with your credentials
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access the API**
   ```
   http://localhost:8080
   ```


##  Production Practices Implemented

-  **Constructor Injection**: No field injection (`@Autowired`)
-  **Immutable Objects**: Java Records for value objects
-  **Rich Domain Models**: Business logic in entities (not anemic)
-  **Separation of Concerns**: Clear layer boundaries
-  **Interface-Based Design**: Depend on abstractions, not implementations
-  **Database Migrations**: Flyway-managed schema (never `ddl-auto: update`)
-  **DTO Pattern**: Never expose entities via API
-  **Global Exception Handling**: Consistent error responses
-  **Security by Default**: JWT stateless authentication
-  **Comprehensive Testing**: Unit + Integration with Testcontainers

##  Security Considerations

- JWT tokens with proper expiration
- Password hashing (BCrypt)
- Method-level authorization
- Input validation at all layers
- SQL injection prevention (JPA/JPQL)
- Rate limiting (future)
- Audit logging

##  API Documentation (Future)

API documentation will be available at:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI Spec: `http://localhost:8080/v3/api-docs`

##  Testing

```bash
# Run all tests
mvn test

# Run integration tests (requires Docker)
mvn verify -Pintegration-tests

# Run with coverage
mvn clean test jacoco:report
```

##  Docker

```bash
# Build image
docker build -t fintech-wallet:latest .

# Run with docker-compose (Day 7)
docker-compose up
```

##  Project Status

| Component | Status | Day |
|-----------|--------|-----|
| Domain Models | ✅ Complete | 1 |
| Domain Ports | ✅ Complete | 1 |
| Application Services | ✅ Complete | 1 |
| JPA Persistence | 🚧 Pending | 2 |
| REST API | 🚧 Pending | 3 |
| Security | 🚧 Pending | 4 |
| Testing | 🚧 Pending | 6 |
| Deployment | 🚧 Pending | 7 |

## 🤝 Contributing

This is a learning project. Feel free to:
- Fork and experiment
- Suggest improvements
- Report issues
- Share your learnings

## 📄 License

This project is for educational purposes.

##  Acknowledgments

- **Spring Framework Team** - Excellent documentation
- **Domain-Driven Design** by Eric Evans
- **Clean Architecture** by Robert C. Martin
- **Hexagonal Architecture** by Alistair Cockburn

---



