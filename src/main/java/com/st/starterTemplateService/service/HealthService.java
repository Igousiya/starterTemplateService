package com.st.starterTemplateService.service;

import org.springframework.boot.health.actuate.endpoint.HealthEndpoint;
import org.springframework.stereotype.Service;

import java.util.Map;


public interface HealthService {
    Map<String, String> getHealthStatus();

}
