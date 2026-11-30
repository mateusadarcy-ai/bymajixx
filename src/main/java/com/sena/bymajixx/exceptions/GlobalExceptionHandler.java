package com.sena.bymajixx.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler (EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> manejarRecursoNoEncontrado(
        EntityNotFoundException ex,
        HttpServletRequest request){

            return construirRespuesta(
            HttpStatus.NOT_FOUND,
            ex.getMessage(),
            request);
        }

    private ResponseEntity<ApiErrorResponse> construirRespuesta(
        HttpStatus status,
        String mensaje,
        HttpServletRequest request){

            ApiErrorResponse error = ApiErrorResponse.builder()
            .timestamp(LocalDateTime.now())
            .status(status.value())
            .error(status.getReasonPhrase())
            .path(request.getRequestURI())
            .build();

            return ResponseEntity
            .status(status)
            .body(error);
        }

}

