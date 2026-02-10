
package com.st.starterTemplateService.dto;

public class ErrorResponse {

    private String status;
    private String code;
    private String message;

    public ErrorResponse(String status,
                         String code,
                         String message) {
        this.status = status;
        this.code = code;
        this.message = message;

    }

    public String getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

}
