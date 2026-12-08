package com.sena.bymajixx.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.BarrioDto;
import com.sena.bymajixx.services.BarrioServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/barrios")
@RequiredArgsConstructor
@SecurityRequirements
@Tag(name = "Barrios", description = "Operaciones de consulta de barrios")
public class BarrioController {

    
    // Servicio encargado de gestionar las consultas
    private final BarrioServices barrioServices;

// 1. CONSULTAR TODOS LOS BARRIOS
    
    @Operation(summary = "Listar barrios", description = "Retorna todos los barrios registrados "
            + "ordenados alfabéticamente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consulta exitosa"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping
    public ResponseEntity<List<BarrioDto>> listarTodas() {

        return ResponseEntity.ok(
                barrioServices.listarTodas());
    }

// 2. CONSULTAR BARRIO POR CÓDIGO

    @Operation(summary = "Consultar barrio por código", description = "Retorna un barrio mediante "
            + "su código")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Barrio encontrado"),
            @ApiResponse(responseCode = "404", description = "Barrio no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{codigo}")
    public ResponseEntity<BarrioDto> buscarPorCodigo(

            @Parameter(description = "Código del barrio", example = "05001") @PathVariable("codigo") String codigo) {

        return ResponseEntity.ok(
                barrioServices.buscarPorCodigo(codigo));
    }

// 3. CONSULTAR BARRIOS POR LOCALIDAD

    @Operation(summary = "Consultar barrios por localidad", description = "Retorna los barrios pertenecientes "
            + "a una localidad específica")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consulta exitosa"),
            @ApiResponse(responseCode = "404", description = "Localidad no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    
    @GetMapping("/localidad/{codigo}")
    public ResponseEntity<List<BarrioDto>> buscarPorLocalidad(

            @Parameter(description = "Código de la localidad", example = "25") @PathVariable("codigo") String codigo) {

        return ResponseEntity.ok(
                barrioServices.buscarPorLocalidad(codigo));
    }
}
