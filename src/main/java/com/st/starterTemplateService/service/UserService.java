package com.st.starterTemplateService.service;

import com.st.starterTemplateService.dto.UserRequest;
import com.st.starterTemplateService.dto.UserResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    public UserResponse process(UserRequest request) {
        String requestId = UUID.randomUUID().toString();

        try {
            log.info(
                    "Received request. requestId={}, userId={}, value={}",
                    requestId,
                    request.getUserId(),
                    request.getValue()
            );

            // -----------------------
            // Business logic here
            // -----------------------

            log.info("Successfully processed requestId={}", requestId);

            return new UserResponse("SUCCESS", requestId);

        } catch (Exception ex) {

            log.error(
                    "Failed to process requestId={}, userId={}",
                    requestId,
                    request.getUserId(),
                    ex
            );

            // Option 1: return failure response
            return new UserResponse("FAILED", requestId);

            // Option 2 (better for large systems):
            // throw new RuntimeException("Processing failed");
        }
    }
}
