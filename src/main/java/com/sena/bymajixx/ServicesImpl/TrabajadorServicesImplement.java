package com.sena.bymajixx.ServicesImpl;

import com.sena.bymajixx.repositoryes.UsuarioAuthRolRepository;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.bymajixx.dto.TrabajadorDto;
import com.sena.bymajixx.dto.TrabajadorDtoRespose;
import com.sena.bymajixx.mappers.TrabajadorMapper;
import com.sena.bymajixx.models.TiposTrabajador;
import com.sena.bymajixx.models.Trabajador;
import com.sena.bymajixx.models.auth.Rol;
import com.sena.bymajixx.models.auth.UsuarioAuth;
import com.sena.bymajixx.models.auth.UsuarioAuthRol;
import com.sena.bymajixx.repositoryes.TipoTrabajadorRepository;
import com.sena.bymajixx.repositoryes.TrabajadorRepository;
import com.sena.bymajixx.repositoryes.UsuarioAuthRepository;
import com.sena.bymajixx.services.TrabajadorServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class TrabajadorServicesImplement implements TrabajadorServices {
    private final UsuarioAuthRolRepository usuarioAuthRolRepository;
    private final TrabajadorRepository trabajadorRepository;
    private final TrabajadorMapper trabajadorMapper;
    private final TipoTrabajadorRepository tipoTrabajadorRepository;

    private final UsuarioAuthRepository usuarioAuthRepository;


    

    @Override 
    @Transactional

    public TrabajadorDtoRespose guardar(TrabajadorDto trabajadorDto){

        if (tipoTrabajadorRepository.existsById(trabajadorDto.getTipTrab())) {
            throw new IllegalArgumentException("El usuario ya existe");
        }

        TiposTrabajador tipoTrabajador = tipoTrabajadorRepository.findById(trabajadorDto.getTipTrab())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de trabajador no encontrado"));

                Rol rol = tipoTrabajador.getRol();
                if (rol == null) {
                    throw new EntityNotFoundException("Rol no encontrado para el tipo de trabajador");
                }


        Trabajador trabajador = trabajadorMapper.convertToEntity(trabajadorDto);
                trabajador.setTiposTrabajador(null);
                trabajador.setSalario(trabajadorDto.getSalario());
                trabajador.setEstado(trabajadorDto.getEstado());

                Trabajador trabajadorGuardado = trabajadorRepository.save(trabajador);
                UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                        .usuario(trabajadorGuardado)
                        
                        .build();

                        usuarioAuthRepository.save(usuarioAuth);

            UsuarioAuthRol asignacion = UsuarioAuthRol.builder()
                    .usuarioAuth(usuarioAuth)
                    .rol(rol)
                    .activo(true)
                .fechaAsignacion(LocalDateTime.now())
                .observacion("Rol asignado automaticamente segun el cargo")
                .build();
            usuarioAuthRolRepository.save(asignacion);

            return trabajadorMapper.convierteDto(trabajadorGuardado);
        }


        @Override
        @Transactional (readOnly = true)
        public List<TrabajadorDtoRespose> Listartodos(){
            return trabajadorRepository.findAll()
            .stream()
                .map(trabajadorMapper::convierteDto)
                .toList();
        }
        
        @Override
        @Transactional (readOnly = true)
        public TrabajadorDtoRespose buscarPorId(Long id){
            Trabajador trabajador = trabajadorRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));
            return trabajadorMapper.convierteDto(trabajador);
        }

        @Override 
        @Transactional (readOnly = true)
        public TrabajadorDtoRespose actualizar(Long id, TrabajadorDto trabajadorDto){
            Trabajador trabajadorExistente = trabajadorRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));

            trabajadorExistente.setNom(trabajadorDto.getNomb());
            trabajadorExistente.setApe(trabajadorDto.getApell());
            trabajadorExistente.setCorr(trabajadorDto.getCorre());
            trabajadorExistente.setBarr(trabajadorDto.getBarri());
            trabajadorExistente.setLocal(trabajadorDto.getLocali());
            trabajadorExistente.setTel(trabajadorDto.getTele());
            trabajadorExistente.setSalario(trabajadorDto.getSalario());
            trabajadorExistente.setEstado(trabajadorDto.getEstado());
            trabajadorExistente.setTurno(trabajadorDto.getTurno());
            trabajadorExistente.setTiposTrabajador(null); 

            Trabajador trabajadorActualizado = trabajadorRepository.save(trabajadorExistente);
            return trabajadorMapper.convierteDto(trabajadorActualizado);
        }

        @Override
        @Transactional
        public TrabajadorDtoRespose eliminar(Long id) {
            Trabajador trabajador = trabajadorRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));
            TrabajadorDtoRespose trabajadorEliminado = trabajadorMapper.convierteDto(trabajador);
            trabajadorRepository.delete(trabajador);
            return trabajadorEliminado;
        }
    }