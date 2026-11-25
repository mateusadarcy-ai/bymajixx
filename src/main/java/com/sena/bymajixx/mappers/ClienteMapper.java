package com.sena.bymajixx.mappers;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
import com.sena.bymajixx.models.Cliente;

public interface ClienteMapper {

    // de Cliente a ClienteDto
    ClienteDtoResponsety toDto(Cliente cliente);

    // de Cliente dto a cliente
    Cliente toEntidad(ClienteDto clienteDto);
}
