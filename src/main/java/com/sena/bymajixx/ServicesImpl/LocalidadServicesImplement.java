package com.sena.bymajixx.ServicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.bymajixx.dto.LocalidadDto;
import com.sena.bymajixx.exceptions.RecursoNoEncontradoException;
import com.sena.bymajixx.models.Localidad;
import com.sena.bymajixx.repositoryes.LocalidadRepository;
import com.sena.bymajixx.services.LocalidadServices;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LocalidadServicesImplement implements LocalidadServices {

        //repositorio encargado de consultar las localidades
        private final LocalidadRepository localidadRepository;

        @Override
        public List<localidadRepository> listarTodos () {

            return localidadRepository
            .findAllByOrderByNombreAsc()
            .stream()
            .map(localidades -> convertirDto(localidad))
            .toList();
        }

        @Override

        public LocalidadDto buscarPorCodigo (String codigo) {

            //consultar las localidades en la base de datos
            Localidad localidad = localidadRepository
            .findById(codigo)
            .orElseThrow(() -> new RecursoNoEncontradoException(
                "Localidad no encontrada: "
                + codigo));

                //retornar la inf mediante un DTO
                return convertirDto(localidad);

        }

        3. Pasar entidad a DTO

        private LocalidadDto convertirDto(
            Localidad localidad) {

                return new  LocalidadDto(
                    localidad.getCodigo(),
                    localidad.getNombres());
            }
    }

