# Confluent Metrics Ingestion

Python service that polls Confluent Cloud Metrics API for cluster, topic, connector, and compute pool metrics, then forwards telemetry to Dynatrace via OTLP. Handles dimension label mapping, metric batching, and retry logic for reliable observability pipeline.

**Tech Stack:** Python 3.11, requests, opentelemetry-sdk, prometheus-client, Flask (healthcheck), Poetry

**Run Locally:** `poetry install && poetry run python src/main.py`