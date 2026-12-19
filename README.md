# Project-Pay

An event-driven, distributed payment processing backend built with **Java**, **Spring Boot**, **Apache Kafka**, and **PostgreSQL**. The repository is structured as a multi-module monorepo isolating API ingress, behavioral fraud/risk evaluation, core balance ledger management, and shared Data Transfer Objects (DTOs).

## Architecture Overview

```text
Client Request
      │
      ▼
┌───────────────────┐
│  ingress-service  │  (API routing & request validation)
└─────────┬─────────┘
          │  Apache Kafka (async event stream)
          ▼
┌───────────────────┐
│fraud-shield-service│ (Real-time transaction & risk monitoring)
└─────────┬─────────┘
          │  Apache Kafka (verified payment events)
          ▼
┌───────────────────┐
│  ledger-service   │  (Core balance & transaction ledger)
└─────────┬─────────┘
          │
          ▼
    PostgreSQL (DB)
```

All inter-service event contracts and serialization schemas live inside `common-dto` to enforce strict type safety and schema consistency across the distributed services.

## Repository Structure

```text
project-pay/
├── common-dto/              # Shared DTO library for type-safe Kafka serialization
├── ingress-service/         # Entry-point microservice for payment API routing
├── fraud-shield-service/    # Asynchronous risk and fraud scoring microservice
└── ledger-service/          # Core balance management and ledger persistence service
```

## Tech Stack

* **Language:** Java
* **Framework:** Spring Boot (Microservices)
* **Messaging / Event Streaming:** Apache Kafka
* **Database:** PostgreSQL
* **Build Tool:** Maven

## Getting Started

### Prerequisites
* Java 21+
* Maven 3.8+
* Apache Kafka (local or cloud-hosted)
* PostgreSQL

### Build Locally
Clone the repository and package each module (or build from the root if using a parent POM):

```bash
git clone https://github.com/Sajal-Prince/project-pay.git
cd project-pay

# Build shared DTO module first
cd common-dto && mvn clean install && cd ..

# Build individual services
cd ingress-service && mvn clean package -DskipTests && cd ..
cd fraud-shield-service && mvn clean package -DskipTests && cd ..
cd ledger-service && mvn clean package -DskipTests && cd ..
```

### Configuration
Configure your database credentials and Kafka bootstrap servers via environment variables or each service's `application.yml` / `application.properties` before running. Avoid committing live credentials or `.env` files to version control.

## Running the Services

Start each microservice in a separate terminal:

```bash
# Terminal 1
cd ingress-service && mvn spring-boot:run

# Terminal 2
cd fraud-shield-service && mvn spring-boot:run

# Terminal 3
cd ledger-service && mvn spring-boot:run
```

## Design Highlights

* **Separation of Concerns:** Ingress routing, fraud detection, and ledger state mutations are isolated into independent services for maintainability and fault tolerance.
* **Decoupled Asynchronous Messaging:** Apache Kafka enables non-blocking, high-throughput communication between services, preventing cascading failures.
* **Centralized Event Contracts:** `common-dto` eliminates duplicated payload definitions across repositories and ensures consistent serialization.

## Author

**Sajal Shrivastava**  
[GitHub](https://github.com/Sajal-Prince) · [LinkedIn](https://www.linkedin.com/in/sajal-shrivastava-102735323)