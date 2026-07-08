package com.infosys.gateway.config;

import com.foam.FoamInstrumentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import javax.annotation.PostConstruct;

@Configuration
public class FoamConfig {

    @Value("${foam.api.key}")
    private String foamApiKey;

    @Value("${spring.application.name}")
    private String serviceName;

    @Value("${foam.environment:production}")
    private String environment;

    @PostConstruct
    public void initFoam() {
        FoamInstrumentation.init(serviceName, environment, foamApiKey);
        System.out.println("Foam instrumentation initialized for " + serviceName);
    }
}