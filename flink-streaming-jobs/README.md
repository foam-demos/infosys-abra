# Flink Streaming Jobs

Apache Flink streaming applications for real-time analytics, aggregations, and stateful event processing on Confluent Platform. Includes watermarking, windowing, checkpointing, and state backend configuration for fault tolerance.

**Tech Stack:** Java 17, Apache Flink 1.18, Kafka connector, RocksDB state backend, Maven

**Run Locally:** `./mvnw clean package && flink run target/flink-streaming-jobs.jar`