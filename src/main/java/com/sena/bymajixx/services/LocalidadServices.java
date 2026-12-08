package com.sena.bymajixx.services;

import java.util.List;

import com.sena.bymajixx.dto.LocalidadDto;

public interface LocalidadServices {

    // Consultar todas las localidades
    List<LocalidadDto> listarTodos();

    // Consultar una localidad por su código
    LocalidadDto buscarPorCodigo(String codigo);
}
