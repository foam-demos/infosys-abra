package com.infosys.flink.config;

import com.foam.FoamInstrumentation;
import org.apache.flink.configuration.Configuration;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;

public class FoamConfig {

    public static void initFoam(StreamExecutionEnvironment env) {
        Configuration conf = new Configuration();
        String serviceName = conf.getString("foam.service.name", "flink-streaming-jobs");
        String apiKey = conf.getString("foam.api.key", "");
        String environment = conf.getString("foam.environment", "production");

        FoamInstrumentation.init(serviceName, environment, apiKey);
        System.out.println("Foam instrumentation initialized for " + serviceName);
    }
}