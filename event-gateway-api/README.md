# Event Gateway API

REST API gateway for secure Kafka event production and consumption. Provides HTTP endpoints with OAuth2 authentication, schema registry integration for Avro/JSON validation, rate limiting, and audit logging.

**Tech Stack:** Java 17, Spring Boot 3.2, Spring Kafka, Confluent Schema Registry client, Spring Security OAuth2

**Run Locally:** `./mvnw spring-boot:run -Dspring-boot.run.profiles=local`