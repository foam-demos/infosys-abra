import foam
import os

foam.init(
    service_name="confluent-metrics-ingestion",
    is_production=os.getenv("ENVIRONMENT") == "production",
    api_key=os.getenv("FOAM_API_KEY"),
)

print("Foam instrumentation initialized for confluent-metrics-ingestion")

# Application bootstrap continues...