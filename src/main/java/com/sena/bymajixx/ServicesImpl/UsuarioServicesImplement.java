package com.sena.bymajixx.ServicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.bymajixx.dto.UsuarioDto;
import com.sena.bymajixx.mappers.UsuarioMapper;
import com.sena.bymajixx.models.Usuario;
import com.sena.bymajixx.models.auth.UsuarioAuth;
import com.sena.bymajixx.repositoryes.LocalidadRepository;
import com.sena.bymajixx.repositoryes.UsuarioRepository;
import com.sena.bymajixx.services.UsuarioServices;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServicesImplement implements UsuarioServices {

    //Inyeccion de dependencias mediante constructor, gracias a la anotacion
    //@RequiredArgsConstructor de Lombok

    private final UsuarioRepository usuarioRepository;
    private final UsuarioAuth UsuarioAuthRepository;
    private final UsuarioMapper usuarioMapper;
    private final LocalidadRepository localidadRepository;

    @Override
    public UsuarioDto guardar(UsuarioDto usuarioDto){
        Usuario usuario = usuarioMapper.convertToEntity(usuarioDto);
        usuario.setId(null);
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return usuarioMapper.convierteDto(usuarioGuardado);
    }
    public List<UsuarioDto> listarTodos(){
        return usuarioRepository.findAll()
        .stream()
        .map(usuarioMapper::convierteDto)
        .toList();
    }

    @Override
    public UsuarioDto buscarPorId(Long id){
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(()-> new EntityNotFoundException(
                "Usuario no encontrado con ID:" + id));
        return usuarioMapper.convierteDto(usuario);
    }

    //Actualizar usuario
    @Override
    public UsuarioDto actualizar(Long id, UsuarioDto usuarioDto){
        Usuario usuarioEncontrado = usuarioRepository.findById(id)
            .orElseThrow(()-> new EntityNotFoundException("No encontrado usuario con ID:" + id));

            //Actualizar datos
            usuarioEncontrado.setNom(usuarioDto.getNomb());
            usuarioEncontrado.setApe(usuarioDto.getApell());
            usuarioEncontrado.setCorr(usuarioDto.getCorre());
            usuarioEncontrado.setLocal(usuarioDto.getLocali());
            usuarioEncontrado.setBarr(usuarioDto.getBarri());
            usuarioEncontrado.setTel(usuarioDto.getTele());

            Usuario usuarioActualizado = usuarioRepository.save(usuarioEncontrado);
            return  usuarioMapper.convierteDto(usuarioActualizado);
    }

    //Eliminar usuario
    @Override
    @Transactional
    public void  cambioestado (Long id) {

        if (! usuarioRepository.existsById(id)) {
            throw new EntityNotFoundException(
                "Usuario con :" + id + "No encontrado");
        }
        usuarioRepository.deleteById(id);
    }
}


