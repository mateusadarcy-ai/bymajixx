package com.sena.bymajixx.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

/*
 * Clase que representa la respuesta de error de la API.
 * definimos la estructura de la respuesta de error que se enviará al cliente
 * cuando ocurra una excepción en la API.
 */
@Getter
@Builder
@AllArgsConstructor
/*
 * No necesitamos @Setter, puesto que una vez construida la respuesta de error
 * no necesitamos modificarla.
 */
public class ApiErrorResponse {

    private LocalDateTime timestamp;
    private  String message;
    private  int status;
    private  String error;
    private  String path;

     // Colección de errores asociados a los campos
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> errores;
}
