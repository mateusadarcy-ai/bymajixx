package com.sena.bymajixx.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BarrioDto {

    // Código del barrio
    private String codigo;

    // Nombre del barrio
    private String nombre;

    // Código de la localidad a la que pertenece
    private String codigoLocalidad;
}
