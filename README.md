

## ShopStream Microservices

A real-world e-commerce backend built to practice Spring Boot microservices, Docker, PostgreSQL, Apache Kafka, Keycloak, and collaborative Git workflows.

## Architecture Overview

- `api-gateway`: Single entry point routing external requests and enforcing auth.
- `discovery-server`: Netflix Eureka service registry.
- `product-service`: Product catalog management (PostgreSQL).
- `inventory-service`: Stock tracking and reservation (PostgreSQL).
- `order-service`: Order creation, synchronous inventory checks, and Kafka event publishing (PostgreSQL).
- `notification-service`: Asynchronous email notifications via Kafka & Mailpit.

## Tech Stack

- Java, Spring Boot, Spring Cloud
- PostgreSQL & Flyway
- Docker & Docker Compose
- Apache Kafka
- Keycloak (OAuth2 / JWT)
- Resilience4j, Testcontainers, Postman
