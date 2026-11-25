package com.sena.bymajixx.ServicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
import com.sena.bymajixx.mappers.ClienteMapper;
import com.sena.bymajixx.models.Cliente;
import com.sena.bymajixx.models.TiposCliente;

import com.sena.bymajixx.repositoryes.ClienteRepository;
import com.sena.bymajixx.repositoryes.TipoClienteRepository;
import com.sena.bymajixx.services.ClienteServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServicesImplement implements ClienteServices{
    
    private  final ClienteRepository clienteRepository;
    private  final ClienteMapper clienteMapper;
    private final TipoClienteRepository tipoClienteRepository;

    @Override 
    public ClienteDtoResponsety guardar(ClienteDto clienteDto){

        //buscar id de tipocliente base de datos
        TiposCliente tipo = tipoClienteRepository.findById(clienteDto.getTipCli())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de cliente no encontrado"));

        //convierte el dto a entidad
        Cliente cliente = clienteMapper.toEntidad(clienteDto);
        
        //El id del cliente debe ser nul porque es autoincremental
        cliente.setId(null);

        //Asigna tipoCliente "id"
        cliente.setTipoCliente(tipo);

        //Inicializa los puntos en 0 al crear un nuevo cliente
        cliente.setPuntos(0);

        //Guardar el cliente en la base de datos 
        Cliente clienteGuardado = clienteRepository.save(cliente);
        return clienteMapper.toDto(clienteGuardado);
    }
    
    public List<ClienteDtoResponsety> listarTodos(){
        return clienteRepository.findAll()
        .stream()
        .map(clienteMapper::toDto)
        .toList();
    }

    @Override 
    public ClienteDtoResponsety buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID:" + id));
        return clienteMapper.toDto(cliente);
    }

    //Actualizar cliente
    @Override
    public  ClienteDtoResponsety actualizar(Long id, ClienteDto dto){
        Cliente clienteEncontrado = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro cliente con ID:"+ id));

                //Actualizar datos
                clienteEncontrado.setNom(dto.getNomb());
                clienteEncontrado.setApe(dto.getApell());
                clienteEncontrado.setCorr(dto.getCorre());
                clienteEncontrado.setLocal(dto.getLocali());
                clienteEncontrado.setUbi(dto.getUbic());
                clienteEncontrado.setTel(dto.getTele());


                //atributos propios de cliente
                clienteEncontrado.setTipoCliente(tipoClienteRepository.findById(dto.getTipCli())
                .orElseThrow(() -> new EntityNotFoundException(
                    "No se encontro Tipo de cliente con ID:" + dto.getTipCli())));
                clienteEncontrado.setAler(dto.getAlerg());
                clienteEncontrado.setPuntos(dto.getPuntos());
                
                Cliente clienteActualizado = clienteRepository.save(clienteEncontrado);
                return clienteMapper.toDto(clienteActualizado);
    }

    //Eliminar cliente 
    @Override 
    public String eliminar (Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente no encontrado con ID:" + id));
                clienteRepository.delete(cliente);
                return "Cliente eliminado con ID:" + id;
    }

}
