package com.senpaiclub.senpaiclub.infra.Security;

import com.senpaiclub.senpaiclub.infra.RestErrorMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class SecurityDeniedHandler implements AccessDeniedHandler {
    private final ObjectMapper objectMapper;

    public SecurityDeniedHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException)
            throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.FORBIDDEN.value(),
                "Você não tem permissão para isso");

        objectMapper.writeValue(response.getWriter(), threatResponse);
    }
}
