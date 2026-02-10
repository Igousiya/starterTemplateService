package com.st.starterTemplateService.dto;


public class UserResponse {
    private final String status;
    private final String requestId;

    public UserResponse(String status, String requestId) {
        this.status = status;
        this.requestId = requestId;
    }

    public String getStatus() {
        return status;
    }

    public String getRequestId() {
        return requestId;
    }
}
