package com.sena.bymajixx.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.auth.Rol;

public interface RolRepository extends JpaRepository<Rol, Byte> {
    // Este metodo es para buscar un rol por su nombre
    Optional<Rol> findByNombres(String nombre);
}
