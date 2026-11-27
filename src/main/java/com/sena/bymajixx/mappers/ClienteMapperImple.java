package com.sena.bymajixx.mappers;

import org.springframework.stereotype.Component;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
import com.sena.bymajixx.models.Cliente;

@Component 
public class ClienteMapperImple implements ClienteMapper {

    @Override
    public  ClienteDtoResponsety toDto (Cliente cliente) {
        if (cliente == null) {
            return null;
            
        }

        return  ClienteDtoResponsety.builder()
        .id(cliente.getId())
        .nomb(cliente.getNom())
        .apell(cliente.getApe())
        .ubic(cliente.getUbi())
        .tele(cliente.getTel())
        .corre(cliente.getCorr())
        //Ubicacion
        .locali(cliente.getLocal())
        /*.barrio(cliente.getBarrio()) */

        //Atributos de ClienteDtoResponsety
        .tipCli(cliente.getTipoCliente().getId())
        .puntos(cliente.getPuntos())
        .alerg(cliente.getAler())
        .build();

    }


    @Override 
    public Cliente toEntidad( ClienteDto clienteDto) {

    //Este es para validar que tenga datos
    if (clienteDto == null) {
            return null;
            
        }

        return  Cliente.builder()
        .id(clienteDto.getId())
        .nom(clienteDto.getNomb())
        .ape(clienteDto.getApell())
        .ubi(clienteDto.getUbic())
        .tel(clienteDto.getTele())
        .local(clienteDto.getLocali())
        .corr(clienteDto.getCorre())

        //Atributos de ClienteDto
        .tipoCliente (null)//se establece null, ya que se asignará posteriormente en el servicio
        /* .localidad(null)*/
        
        // No es necesario mapear tipo de cliente porque
        // tiene relacion con la entidad TiposCliente
        .puntos(0) // Inicializa los puntos en 0 al crear un nuevo cliente
        .aler(clienteDto.getAlerg())
        .build();
    }
}
