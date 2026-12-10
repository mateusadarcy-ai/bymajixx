package com.sena.bymajixx.services;

import java.util.List;

import com.sena.bymajixx.dto.BarrioDto;

public interface BarrioServices {

    // Consultar todos los barrios
    List<BarrioDto> listarTodas();

    // Consultar un barrio por su código
    BarrioDto buscarPorCodigo(String codigo);

    // Consultar los barrios de una localidad
    List<BarrioDto> buscarPorLocalidad(String codigo);
}
