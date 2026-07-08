# Kafka Connect Pipeline Service

Manages lifecycle of Kafka Connect connectors for CDC, database syncs, and cloud integrations. Provides REST API for connector creation, monitoring, and failure recovery. Tracks DLQ growth and connector health metrics.

**Tech Stack:** Java 17, Spring Boot 3.2, Kafka Connect REST API client, PostgreSQL, Micrometer

**Run Locally:** `./mvnw spring-boot:run` or `docker-compose up`