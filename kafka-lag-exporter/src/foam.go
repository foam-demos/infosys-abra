package main

import (
	"github.com/foam-ai/foam-go"
	"log"
)

func main() {
	foam.Init(foam.Config{
		ServiceName: "kafka-lag-exporter",
		Environment: getEnv("ENVIRONMENT", "production"),
		APIKey:      getEnv("FOAM_API_KEY", ""),
	})

	log.Println("Foam instrumentation initialized for kafka-lag-exporter")

	// Application bootstrap continues...
}