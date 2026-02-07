package com.wms.auth.exception;

import com.wms.auth.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
@Slf4j
public class EntryPointExceptionHandler implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException {
        int statusCode = (authException instanceof InsufficientAuthenticationException)
                ? HttpServletResponse.SC_FORBIDDEN
                : HttpServletResponse.SC_UNAUTHORIZED;
        ApiResponse<String> apiResponse = new ApiResponse<>();
        apiResponse.setStatusCode(statusCode);
        apiResponse.setMessage(authException.getMessage());

        String json = objectMapper.writeValueAsString(apiResponse);

        response.setStatus(statusCode);
        response.setContentType("application/json");
        response.getWriter().write(json);
    }
}
