package com.sena.bymajixx.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice 
public class GlobaExceptionHandler {
    //Excepeciones predefinidas

    @ExceptionHandler (EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> manejarRecursoNoEncontrado(
        EntityNotFoundException ex,
        HttpServletRequest request){

        }
        return construirRespuesta(
            HttpStatus.NOT_FOUND,
            ex.getMessage(),
            request
        );
    

    //argumentos invalidos

    @ExceptionHandler (IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> manejarArgumentosInvalido(
        IllegalArgumentException ex,
        HttpServletRequest request){

        }
        return construirRespuesta(
            HttpStatus.BAD_REQUEST,
            ex.getMessage(),
            request
        );

    //Excepciones personalizadas independientes

    @ExceptionHandler (RecursoNoEncontradoException.class)
    public ResponseEntity<ApiErrorResponse> manejarRecursoNoEncontrado(
        RecursoNoEncontradoException ex,
        HttpServletRequest request){
            return construirRespuesta(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request
            );
        }


        //recurso duplicado

        @ExceptionHandler (RecursoDuplicadoException.class)
        public ResponseEntity<ApiErrorResponse> manejarRecursoDuplicado(
            RecursoDuplicadoException ex,
            HttpServletRequest request){
                return construirRespuesta(
                    HttpStatus.CONFLICT,
                    ex.getMessage(),
                    request);
        }

    //excepciones personalizadas anidadas

    @ExceptionHandler(ReglasNegocioException.class)
    public ResponseEntity<ApiErrorResponse> manejarReglasNegocio(
        ReglasNegocioException ex,
        HttpServletRequest request){
            return construirRespuesta(
                HttpStatus.UNPROCESSABLE_CONTENT,
                ex.getMessage(),
                request
            );
        }
}