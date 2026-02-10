package com.st.starterTemplateService.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Profile("prod")
public class CustomHealthService implements HealthService{

    private static final Logger log = LoggerFactory.getLogger(CustomHealthService.class);

    @Override
    public Map<String, String> getHealthStatus() {
        try {
            log.info("Returning custom health status: UP");
            return Map.of("status", "UP");

        } catch (Exception ex) {
            log.error("Error while generating custom health status", ex);

            // Safe fallback
            return Map.of("status", "DOWN");
        }
    }

}

