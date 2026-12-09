package com.sena.bymajixx.ServicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.bymajixx.dto.BarrioDto;
import com.sena.bymajixx.exceptions.RecursoNoEncontradoException;
import com.sena.bymajixx.models.Barrio;
import com.sena.bymajixx.repositoryes.BarrioRepository;
import com.sena.bymajixx.repositoryes.LocalidadRepository;
import com.sena.bymajixx.services.BarrioServices;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)

public class BarrioServicesImplement implements BarrioServices {

    // Repositorio encargado de consultar las barrios
    private final BarrioRepository barrioRepository;

    // Repositorio encargado de consultar las localidades
    private final LocalidadRepository localidadRepository;

    // 1. CONSULTAR TODOS LOS BARRIOS

    @Override
    public List<BarrioDto> listarTodas() {

        return BarrioRepository
                .findAllByOrderByNombreAsc()
                .stream()
                .map(barrio -> convertirDto (barrio))
                .toList();
    }

    // 2. CONSULTAR BARRIO POR CÓDIGO


    @Override
    public BarrioDto buscarPorCodigo(String codigo) {

        // Consultar el barrio en la base de datos
        Barrio barrio = barrioRepository
                .findById(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Barrio no encontrado: " + codigo));

        // Retornar la información mediante un DTO
        return convertirDto(barrio);
    }

    // 3. CONSULTAR BARRIOS POR LOCALIDADES

    @Override
    public List<BarrioDto> buscarPorLocalidad(String codigo) {

        // Verificar que la localidad exista
        if (localidadRepository.existsById(codigo)) {

            throw new RecursoNoEncontradoException(
                    "Localidad no encontrada: " + codigo);
        }

        // Consultar los barrios pertenecientes a la localidad
        return barrioRepository
                .findByLocalidadCodigoOrderByNombreAsc(codigo)
                .stream()
                .map(barrio -> convertirDto(barrio))
                .toList();
    }
    // 4. CONVERTIR ENTIDAD A DTO

    private BarrioDto convertirDto(Barrio barrio) {

        return new BarrioDto(
                barrio.getCodigo(),
                barrio.getNombre(),
                barrio.getLocalidad().getCodigo());
    }
}


