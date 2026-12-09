package com.sena.bymajixx.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.Localidad;

public interface LocalidadRepository extends JpaRepository<Localidad, String> {

    List<Localidad> findAllByOrderByNombreAsc(String codigo);

}
