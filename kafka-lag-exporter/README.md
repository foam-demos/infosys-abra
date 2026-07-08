# Kafka Lag Exporter Service

Prometheus exporter for monitoring Kafka consumer group lag across Confluent Cloud clusters. Scrapes consumer group offsets, topic partition high watermarks, and computes lag metrics. Exports dimensions including consumer group, topic, partition, and cluster ID for Dynatrace/Grafana visualization.

**Tech Stack:** Go 1.21, Kafka client library (confluent-kafka-go), Prometheus client, Docker

**Run Locally:** `docker-compose up` or `go run cmd/exporter/main.go --config config/dev.yaml`