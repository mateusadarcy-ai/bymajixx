package com.sena.bymajixx.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.Barrio;

public interface BarrioRepository extends JpaRepository<Barrio, String> {

    // Consultar todos los barrios ordenados alfabéticamente
    List<Barrio> findAllByOrderByNombreAsc();

    // Consultar los barrios de una localidad
    List<Barrio> findAllByOrderByNombreAsc(String codigo);

    // Consultar los barrios de una localidad
    // ordenados alfabéticamente
    List<Barrio> findByLocalidadCodigoOrderByNombreAsc(
            String codigo);
}
