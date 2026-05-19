<p align="center">
  <a href="./README.md">
    <img src="https://img.shields.io/badge/lang-Spanish-red.svg" alt="Spanish Version">
  </a>
</p>

<div align="center" style="background-color: #d90429; padding: 20px; border-radius: 0px; width: full; margin: 0 auto;">
  <img src="./rsrc/laft-logo.svg" width="200" alt="Laft Logo" />
</div>

<br/>

# Credit Evaluation Ecosystem

**Credit Evaluation Ecosystem** is a robust microservices solution developed with **Quarkus** designed for automated credit evaluation. It utilizes **Hexagonal Architecture** and supports multiple communication protocols (**REST** and **gRPC**) to ensure scalability and high performance.

## 📋 Table of Contents
- [Ecosystem Services](#-ecosystem-services)
- [Communication Protocols](#-communication-protocols)
- [Installation Guide](#-installation-guide)
- [Project Architecture](#-project-architecture)
- [Technologies Used](#-technologies-used)
- [Docker Deployment](#-docker-deployment)
- [Testing](#-testing)

## 🔄 Ecosystem Services

The ecosystem consists of the following services:
- **ms-orchestrator**: Main orchestrator that receives requests and coordinates with other services.
- **ms-dni-validator**: Validates the existence and validity of the DNI (National ID).
- **ms-risks**: Evaluates credit risk based on history and payment capacity.
- **Databases**: Independent PostgreSQL instances for clients, credits, movements, and DNI.
- **Frontend**: Angular application for user interaction.

## 🚀 Communication Protocols

The system allows configuring the internal communication mode:
- **REST API**: Traditional communication via HTTP.
- **gRPC**: High-performance communication using protocol buffers.

## 🚀 Installation Guide

### 1. Prerequisites
- **Java 21** or higher.
- **Maven**.
- **Docker** and **Docker Compose**.
- **Node.js** (for the frontend).

### 2. Local Installation
```bash
# Clone the repository
git clone <repo-url>
cd credit-ecosystem

# Compile all modules
mvn clean install -DskipTests
```

### 3. Execution with Docker
```bash
# Start the entire ecosystem
docker-compose up -d
```

## 🏗 Project Architecture

The project follows **Hexagonal Architecture (Clean Architecture)** principles.

### Architecture Diagram

```mermaid
graph TD
    User[User / Frontend] -->|REST| Orchestrator[ms-orchestrator]
    Orchestrator -->|REST / gRPC| DNI[ms-dni-validator]
    Orchestrator -->|REST / gRPC| Risks[ms-risks]
    
    subgraph "Persistence"
        Orchestrator --> DB_Credits[(DB Credits)]
        Risks --> DB_Clients[(DB Clients)]
        Risks --> DB_Movements[(DB Movements)]
        DNI --> DB_DNI[(DB DNI)]
    end
    
    subgraph "Infrastructure"
        NGINX[Nginx gRPC Gateway] -.-> DNI
        NGINX -.-> Risks
    end
```

## 🛠 Technologies Used

- **Quarkus**: Kubernetes-native Java framework.
- **gRPC**: High-performance RPC framework.
- **PostgreSQL**: Relational database.
- **Angular**: Frontend framework.
- **Nginx**: Load balancer and gRPC gateway.
- **Docker**: Containerization.

## 🧪 Testing

To facilitate endpoint testing, we have included an Insomnia collection.

1.  Download and install [Insomnia](https://insomnia.rest/).
2.  Import the `insomnia-collection.json` file located at the project root.
3.  You will find examples for:
    - Credit evaluation (gRPC Mode).
    - Credit evaluation (REST Mode).
    - DNI validation.
    - Health ping.

### Manual Examples

#### 1. Credit Evaluation (POST)
**Endpoint:** `POST http://localhost:8080/v1/credit-evaluations`
**Body:**
```json
{
  "cedula": "0912345678",
  "montoSolicitado": 5000,
  "tiempoEnAnios": 5,
  "salario": 1500,
  "communicationMode": "GRPC"
}
```

## 🤝 Contribution

Contributions are welcome! Follow the code standards and ensure all tests pass before submitting a PR.

## 👥 Author

<div align="center">
  <img src="https://avatars.githubusercontent.com/u/57549850?v=4" width="100" style="border-radius: 50%;" alt="Luis Arcángel Farro Terán" />
  <br />
  <strong>Luis Arcángel Farro Terán (LAFT)</strong>
  <br />
  <a href="https://github.com/laft17s">@laft17s</a>
</div>

---
License: UNLICENSED
