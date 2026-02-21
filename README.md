# Async Demo Project (Java 25 + Spring Boot 3.4.x)

**Production-grade demo project** demonstrating modern asynchronous programming in Java 25 using Virtual Threads, structured concurrency, REST client calls, database interaction, resilience patterns, metrics, and API documentation.

---

## Table of Contents

- [Project Functions](#project-functions)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Setup and Run](#setup-and-run)
- [Endpoints](#endpoints)
- [Metrics](#metrics)
- [Testing](#testing)
- [OpenAPI / Swagger](#openapi--swagger)
- [Notes](#notes)
- [License](#license)

---

## Project Functions

This project is designed to showcase **modern Java async features** in a realistic production-style microservice environment. The main functions include:

1. **Async Aggregation**
  - Uses **Virtual Threads** and **StructuredTaskScope** to concurrently call multiple external REST services.
  - Demonstrates **async/await style orchestration** in a fully imperative code style.

2. **Resilience and Fault Tolerance**
  - Uses **Resilience4j** for retry, timeout, and fallback on failed external calls.
  - Simulates service failure and chaos delays for testing resiliency.

3. **Database Interaction**
  - Async persistence using **R2DBC with PostgreSQL**.
  - Docker Compose included for easy setup of PostgreSQL container with local data volumes.

4. **Mocking External Services**
  - Uses **WireMock** to simulate external REST services for integration testing.
  - Supports chaos delays (1–2 seconds) and error simulation.

5. **Metrics and Monitoring**
  - **Micrometer + Prometheus** integration to monitor latency of async operations.
  - Exposes actuator endpoints for health and metrics.

6. **API Documentation**
  - Auto-generated **OpenAPI / Swagger** docs for all REST endpoints.
  - Interactive Swagger UI for testing.

7. **Integration Testing**
  - Full end-to-end tests using **WireMock + PostgreSQL**.
  - Validates async orchestration, fallback, retry, and chaos scenarios.

---

## 

### Architecture Description

1. **REST Controller**
  - Exposes `/all-data` endpoint.
  - Delegates requests to Aggregation Service.

2. **Aggregation Service**
  - Uses **StructuredTaskScope** to run multiple external calls in parallel.
  - Aggregates results from Service A and Service B.
  - Fail-fast behavior: if one task fails, the scope cancels remaining tasks.

3. **External Services (A & B)**
  - Service A: normal async call with retry enabled.
  - Service B: fallback enabled; simulates service errors or delays.

4. **RestClient**
  - Spring 3.4.x `@HttpExchange` clients.
  - Interfaces define HTTP contracts for external APIs.

5. **WireMock**
  - Mocks external services for integration tests.
  - Simulates latency, errors, and chaos conditions.

6. **R2DBC / PostgreSQL**
  - Async database operations for storing aggregated or test data.
  - Docker Compose manages container with volume for persistent data.

7. **Resilience4j**
  - Handles retry and timeout for external HTTP calls.
  - Ensures the system remains resilient under load or failure.

8. **Metrics (Micrometer / Prometheus)**
  - Measures latency for each async call.
  - Exposes metrics at `/actuator/prometheus`.

9. **Swagger / OpenAPI**
  - Provides auto-generated documentation for REST endpoints.
  - Interactive UI for testing.

---

## Tech Stack

- **Java 25** – Virtual Threads & StructuredTaskScope
- **Spring Boot 3.4.x** – Web + RestClient + R2DBC
- **PostgreSQL** – async persistence
- **WireMock** – external service mocks
- **Resilience4j** – retry / timeout / fallback
- **Micrometer + Prometheus** – latency metrics
- **Springdoc OpenAPI / Swagger UI** – API docs
- **Maven** – build & dependencies
- **Docker Compose** – PostgreSQL container

---

## Setup and Run

1. Start PostgreSQL container:
    docker compose up -d
2. Swagger UI:
   http://localhost:8080/swagger-ui/index.html
3. OpenAPI JSON: 
   http://localhost:8080/v3/api-docs
4. Prometheus metrics: 
   http://localhost:8080/actuator/prometheus

## Metrics

Проект интегрирован с **Micrometer** и **Prometheus** для мониторинга производительности асинхронных операций.

### Доступ к метрикам

- **Prometheus endpoint**:

## Endpoints
| Endpoint    | Method | Description                                                    |
| ----------- | ------ | -------------------------------------------------------------- |
| `/all-data` | GET    | Aggregates data from multiple external services asynchronously |

## Testing
- Integration tests with WireMock and PostgreSQL
- Validates async orchestration, retries, fallbacks, and chaos scenarios: