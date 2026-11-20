package com.sena.bymajixx.services;

import java.util.List;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;

public interface ClienteServices {
    //Registrar un nuevo cliente
    ClienteDtoResponsety guardar(ClienteDto clienteDto);
    
    //listar todos los clientes
    List<ClienteDtoResponsety> listarTodos();

    //consultar un cliente por su ID
    ClienteDtoResponsety buscarPorId(Long id);

    //Actualizar un cliente
    ClienteDtoResponsety actualizar(Long id, ClienteDto dto);

    //Eliminar un cliente por su ID
    String eliminar(Long id);
}
