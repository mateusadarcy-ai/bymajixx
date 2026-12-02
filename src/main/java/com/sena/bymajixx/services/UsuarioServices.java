package com.sena.bymajixx.services;

import java.util.List;

import com.sena.bymajixx.dto.UsuarioDto;

public interface UsuarioServices {

    //Registrar un nuevo usuario
    UsuarioDto guardar (UsuarioDto usuarioDto);

    //Listar todos los usuarios
    List<UsuarioDto> listarTodos();

    //Consultar un usuario por su ID
    UsuarioDto buscarPorId(Long id);

    //Actualizar un usuario
    UsuarioDto actualizar(Long id, UsuarioDto usuarioDto);

    //Eliminar un usuario por su Id
    void  cambioestado(Long id);

}
