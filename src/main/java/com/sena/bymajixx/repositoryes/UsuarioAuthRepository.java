package com.sena.bymajixx.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sena.bymajixx.models.auth.UsuarioAuth;

import jakarta.persistence.LockModeType;

public interface UsuarioAuthRepository extends JpaRepository<UsuarioAuth, Long> {

    // Metodo para verificar si un usuario ya existe en la base de datos
    boolean existsByUser(String user);

    // Metodo para buscar un usuario por su nombre de usuario
    java.util.Optional<UsuarioAuth> findByUser (String user);

    @Query("""
            SELECT ua FROM UsuarioAuth ua
            LEFT JOIN FETCH ua.usuario u
            LEFT JOIN FETCH ua.roles uar
            LEFT JOIN FETCH uar.rol r
            WHERE ua.user = :user
                        """)
        Optional<UsuarioAuth> findByUserWithRolesAndUsuario(@Param("user") String user);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT ua FROM UsuarioAuth ua
            WHERE ua.user = :user
                        """)
        Optional<UsuarioAuth> findByUserForUpdate(
                        @Param("user") String user);
}
