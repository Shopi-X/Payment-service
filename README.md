# Shopix Payment Service

## Overview
Consumes order events from Kafka and manages payment records. Uses MySQL for
storage.

## Tech and Dependencies
- Java 21 (see `pom.xml`)
- Spring Boot, Spring Data JPA
- MySQL (`shopix_db`)
- Kafka consumer (group `payment-service`)

## Configuration
Edit `src/main/resources/application.properties` as needed.

Key settings:
- `server.port=8083`
- `spring.datasource.url=jdbc:mysql://localhost:3306/shopix_db`
- `spring.kafka.bootstrap-servers=localhost:9092`
- `spring.kafka.consumer.properties.spring.json.value.default.type` for the
  order update payload type

## Run
From this directory:

```bash
./mvnw spring-boot:run
```
