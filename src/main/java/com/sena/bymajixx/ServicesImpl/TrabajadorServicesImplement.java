package com.sena.bymajixx.ServicesImpl;

import java.util.List;


import org.springframework.stereotype.Service;

import com.sena.bymajixx.dto.TrabajadorDto;
import com.sena.bymajixx.dto.TrabajadorDtoRespose;
import com.sena.bymajixx.mappers.TrabajadorMapper;
import com.sena.bymajixx.models.TiposTrabajador;
import com.sena.bymajixx.models.Trabajador;
import com.sena.bymajixx.models.auth.Rol;
import com.sena.bymajixx.repositoryes.TipoTrabajadorRepository;
import com.sena.bymajixx.repositoryes.TrabajadorRepository;
import com.sena.bymajixx.services.TrabajadorServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class TrabajadorServicesImplement implements TrabajadorServices {
    private final TrabajadorRepository trabajadorRepository;
    private final TrabajadorMapper trabajadorMapper;
    private final TipoTrabajadorRepository tipoTrabajadorRepository;

    @Override 
    public TrabajadorDtoRespose guardar(TrabajadorDto trabajadorDto){
        TiposTrabajador tipo = tipoTrabajadorRepository.findById(trabajadorDto.getTipTrab())
        .orElseThrow(()-> new EntityNotFoundException("Tipo de trabajador no encontrado"));
        Trabajador trabajador = trabajadorMapper.convertToEntity(trabajadorDto);
        trabajador.setId(null);
        trabajador.setTiposTrabajador(tipo);
        
        Trabajador trabajadorGuardado =trabajadorRepository.save(trabajador);

        return trabajadorMapper.convierteDto(trabajadorGuardado);
    }

    public List<TrabajadorDtoRespose> Listartodos(){
        return trabajadorRepository.findAll()
        .stream()
        .map((trabajadorMapper::convierteDto))
        .toList();
    }

    @Override 
    public TrabajadorDtoRespose buscarPorId(Long id){

        Trabajador trabajador = trabajadorRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("cliente no encontrado con id: "+ id));
        return trabajadorMapper.convierteDto(trabajador);
    }

    @Override 
    public TrabajadorDtoRespose actualizar(Long id, TrabajadorDto trabajadorDto){
        Trabajador trabajadorencontrado = trabajadorRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("no se encontro trabajador con id "+ id));
        
        trabajadorencontrado.setNom(trabajadorDto.getNomb());
        trabajadorencontrado.setApe(trabajadorDto.getApell());
        trabajadorencontrado.setCorr(trabajadorDto.getCorre());
        trabajadorencontrado.setTel(trabajadorDto.getTele());
        trabajadorencontrado.setLocal(trabajadorDto.getLocali());
        trabajadorencontrado.setUbi(trabajadorDto.getUbic());
        trabajadorencontrado.setTiposTrabajador(tipoTrabajadorRepository.findById(trabajadorDto.getTipTrab())
                            .orElseThrow(() -> new EntityNotFoundException("No se encuentra tipo de Trabajador")));

        //trabajadorEncontrado.setTiposTrabajador(
        //tipoTrabajadorRepository.getReferenceById(trabajadorDto.getTipTrab()));
        trabajadorencontrado.setSalario(trabajadorDto.getSalario());
        trabajadorencontrado.setEstado(trabajadorDto.getEstado());
        trabajadorencontrado.setTurno(trabajadorDto.getTurno());
        Trabajador trabajadoractualizado =trabajadorRepository.save(trabajadorencontrado);
        return trabajadorMapper.convierteDto(trabajadoractualizado);

    }

    @Override 
    public String eliminar(Long id){
        Trabajador trabajador = trabajadorRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("no se encuentra trabajado con id:" + id));
        trabajadorRepository.delete(trabajador);
        return "trabajador eliminado correctamente";
    }/* 
    TiposTrabajador tipTrab = TrabajadorDto.getTipTrab();
    if (rol == null){
        throw new EntityNotFoundException(
            "el cargo no tiene un rol asignado"
        );

    } */


        Trabajador trabajador = trabajadorMapper.convertToEntity(t);
        trabajador.setId(null);
        trabajador.setTipTrab(tipTrap);
        trabajador.setSueldo(trabajadorDto.getSueldo());

}


