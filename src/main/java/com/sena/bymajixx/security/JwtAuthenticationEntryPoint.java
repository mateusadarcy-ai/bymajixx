package com.sena.bymajixx.security;

import java.io.IOException;
import java.net.http.HttpHeaders;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.sena.bymajixx.exceptions.ApiErrorResponse;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor 
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
private final ObjectMapper objectMapper;
    @Override
    public void commence(
        HttpServletRequest request,
        HttpServletResponse response,
        AuthenticationException authException)
        throws IOException, ServletException{
            HttpStatus status = HttpStatus.UNAUTHORIZED;

            ApiErrorResponse error = ApiErrorResponse.builder()
            .timestamp(LocalDateTime.now())
            .status(status.value())
            .error(status.getReasonPhrase())
            .message("se requiere una autenticación válida")
            .path(request.getRequestURI())
            .build();

            response.setStatus(status.value());
            response.setContentType(org.springframework.http.MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write(objectMapper.writeValueAsString(error));
            response.setCharacterEncoding("UTF-8");
            response.setHeader(org.springframework.http.HttpHeaders.WWW_AUTHENTICATE,"bearer");
            objectMapper.writeValue(response.getOutputStream(), error);
        }
    


}
