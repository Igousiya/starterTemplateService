package com.st.starterTemplateService.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.health.actuate.endpoint.HealthEndpoint;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Profile("test")
public class ActuatorHealthService implements HealthService{

    private final HealthEndpoint healthEndpoint;
    private static final Logger log = LoggerFactory.getLogger(ActuatorHealthService.class);

    public ActuatorHealthService(HealthEndpoint healthEndpoint) {
        this.healthEndpoint = healthEndpoint;
    }

    @Override
    public Map<String, String> getHealthStatus() {
        try {
            String status = healthEndpoint.health().getStatus().getCode();
            log.info("Health status fetched successfully: {}", status);

            return Map.of("status", status);

        } catch (Exception ex) {
            log.error("Failed to fetch health status", ex);

            // Fallback response
            return Map.of("status", "DOWN");
        }
    }
}
