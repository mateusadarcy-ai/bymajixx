package com.sena.bymajixx.repositoryes;


import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    //metodo para verificar si un usuario ya existe en la base de datos

}
