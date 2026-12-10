package com.sena.bymajixx.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.LocalidadDto;
import com.sena.bymajixx.services.LocalidadServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/localidades")
@RequiredArgsConstructor
@SecurityRequirements
@Tag(name = "Localidades", description = "Operaciones de consulta de localidades")
public class LocalidadController {

    // Servicio encargado de gestionar las consultas
    private final LocalidadServices localidadServices;

// 1. CONSULTAR TODAS LAS LOCALIDADES


    @Operation(summary = "Listar localidades", description = "Retorna las localidades ordenadas "
            + "alfabéticamente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consulta exitosa"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<LocalidadDto>> listarTodos() {
        
        return ResponseEntity.ok(
                localidadServices.listarTodos());
    }

// 2. CONSULTAR LOCALIDAD POR CÓDIGO


    @Operation(summary = "Consultar localidad por código", description = "Retorna una localidad mediante "
            + "su código")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Localidad encontrada"),
            @ApiResponse(responseCode = "404", description = "Localidad no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{codigo}")
    public ResponseEntity<LocalidadDto> buscarPorCodigo(

            @Parameter(description = "Código de la localidad", example = "05") @PathVariable("codigo") String codigo) {

        return ResponseEntity.ok(
                localidadServices.buscarPorCodigo(codigo));
    }   
}
