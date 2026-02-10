package com.st.starterTemplateService.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.MDC;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

/**
 * RequestIFilter generates or propagates a unique request identifier
 * for every incoming HTTP request.
 *
 * The request ID is:
 * - Read from the incoming header "X-Request-Id" if present
 * - Otherwise generated as a new UUID
 *
 * The ID is stored in MDC (Mapped Diagnostic Context) so that it is automatically
 * included in all log statements for the lifetime of the request.
 *
 * This enables:
 * - End-to-end request tracing
 * - Easier debugging in distributed systems
 * - Correlation of logs across microservices
 */
public class RequestIdFilter extends OncePerRequestFilter {

    public static final String REQUEST_ID = "X-Request-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String requestId = request.getHeader(REQUEST_ID);

        if (requestId == null || requestId.isBlank()) {
            requestId = UUID.randomUUID().toString();
        }

        MDC.put(REQUEST_ID, requestId);
        response.setHeader(REQUEST_ID, requestId);

        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.clear();
        }
    }

}
