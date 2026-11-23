package com.sena.bymajixx.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

    //Optional<Usuario> findByNom(String nom);

}
