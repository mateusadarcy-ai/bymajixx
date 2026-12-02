package com.sena.bymajixx.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.auth.UsuarioAuth;

public interface UsuarioAuthRepository extends JpaRepository<UsuarioAuth, Long> {

    // Metodo para verificar si un usuario ya existe en la base de datos
    boolean existsByUser(String user);

    // Metodo para buscar un usuario por su nombre de usuario
    java.util.Optional<UsuarioAuth> findByUser (String user);
}
