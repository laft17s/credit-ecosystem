<p align="center">
  <a href="./README_EN.md">
    <img src="https://img.shields.io/badge/lang-English-blue.svg" alt="English Version">
  </a>
</p>

<div align="center" style="background-color: #d90429; padding: 20px; border-radius: 0px; width: full; margin: 0 auto;">
  <img src="./rsrc/laft-logo.svg" width="200" alt="Laft Logo" />
</div>

<br/>

# Credit Evaluation Ecosystem

**Credit Evaluation Ecosystem** es una solución de microservicios robusta desarrollada con **Quarkus** diseñada para la evaluación automatizada de créditos. Utiliza una **Arquitectura Hexagonal** y soporta múltiples protocolos de comunicación (**REST** y **gRPC**) para garantizar escalabilidad y alto rendimiento.

## 📋 Tabla de Contenidos
- [Servicios del Ecosistema](#-servicios-del-ecosistema)
- [Protocolos de Comunicación](#-protocolos-de-comunicación)
- [Guía de Instalación](#-guía-de-instalación)
- [Arquitectura del Proyecto](#-arquitectura-del-proyecto)
- [Tecnologías Utilizadas](#-tecnologías-utilizadas)
- [Despliegue con Docker](#-despliegue-con-docker)
- [Pruebas](#-pruebas)

## 🔄 Servicios del Ecosistema

El ecosistema está compuesto por los siguientes servicios:
- **ms-orchestrator**: Orquestador principal que recibe las solicitudes y coordina con los demás servicios.
- **ms-dni-validator**: Valida la existencia y vigencia del DNI.
- **ms-risks**: Evalúa el riesgo crediticio basado en el historial y capacidad de pago.
- **Bases de Datos**: Instancias independientes de PostgreSQL para clientes, créditos, movimientos y DNI.
- **Frontend**: Aplicación Angular para la interacción con el usuario.

## 🚀 Protocolos de Comunicación

El sistema permite configurar el modo de comunicación interna:
- **REST API**: Comunicación tradicional vía HTTP.
- **gRPC**: Comunicación de alto rendimiento mediante buffers de protocolo.

## 🚀 Guía de Instalación

### 1. Requisitos Previos
- **Java 21** o superior.
- **Maven**.
- **Docker** y **Docker Compose**.
- **Node.js** (para el frontend).

### 2. Instalación Local
```bash
# Clonar el repositorio
git clone <url-del-repo>
cd credit-ecosystem

# Compilar todos los módulos
mvn clean install -DskipTests
```

### 3. Ejecución con Docker
```bash
# Levantar todo el ecosistema
docker-compose up -d
```

## 🏗 Arquitectura del Proyecto

El proyecto sigue los principios de **Arquitectura Hexagonal (Clean Architecture)**.

### Diagrama de Arquitectura

```mermaid
graph TD
    User[Usuario / Frontend] -->|REST| Orchestrator[ms-orchestrator]
    Orchestrator -->|REST / gRPC| DNI[ms-dni-validator]
    Orchestrator -->|REST / gRPC| Risks[ms-risks]
    
    subgraph "Persistencia"
        Orchestrator --> DB_Credits[(DB Credits)]
        Risks --> DB_Clients[(DB Clients)]
        Risks --> DB_Movements[(DB Movements)]
        DNI --> DB_DNI[(DB DNI)]
    end
    
    subgraph "Infraestructura"
        NGINX[Nginx gRPC Gateway] -.-> DNI
        NGINX -.-> Risks
    end
```

## 🛠 Tecnologías Utilizadas

- **Quarkus**: Framework Java nativo de Kubernetes.
- **gRPC**: Framework RPC de alto rendimiento.
- **PostgreSQL**: Base de datos relacional.
- **Angular**: Framework frontend.
- **Nginx**: Balanceador de carga y gateway gRPC.
- **Docker**: Containerización.

## 🧪 Pruebas

Para facilitar las pruebas de los endpoints, hemos incluido una colección de Insomnia.

1.  Descarga e instala [Insomnia](https://insomnia.rest/).
2.  Importa el archivo `insomnia-collection.json` ubicado en la raíz del proyecto.
3.  Encontrarás ejemplos para:
    - Evaluación de crédito (Modo gRPC).
    - Evaluación de crédito (Modo REST).
    - Validación de DNI.
    - Ping de salud.

### Ejemplos Manuales

#### 1. Evaluación de Crédito (POST)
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

## 🤝 Contribución

¡Las contribuciones son bienvenidas! Sigue los estándares de código y asegúrate de que todos los tests pasen antes de enviar un PR.

## 👥 Autor

<div align="center">
  <img src="https://avatars.githubusercontent.com/u/57549850?v=4" width="100" style="border-radius: 50%;" alt="Luis Arcángel Farro Terán" />
  <br />
  <strong>Luis Arcángel Farro Terán (LAFT)</strong>
  <br />
  <a href="https://github.com/laft17s">@laft17s</a>
</div>

---
License: UNLICENSED
