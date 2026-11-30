package com.sena.bymajixx.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.bymajixx.dto.UsuarioDto;
import com.sena.bymajixx.models.Usuario;

@Mapper (componentModel = "spring")
public interface UsuarioMapper {


// convertir de Entidad a DTO
@Mapping (source = "nom", target ="nomb")
@Mapping (source = "ape", target ="apell")
@Mapping (source = "corr", target ="corre")
@Mapping (source = "barr", target ="barri")
@Mapping (source = "local", target ="locali")
@Mapping (source = "tel", target ="tele")
UsuarioDto convierteDto (Usuario usuario);

// convertir de DTO a Entidad
@Mapping (source = "nomb", target ="nom")
@Mapping (source = "apell", target ="ape")
@Mapping (source = "corre", target ="corr")
@Mapping (source = "barri", target ="barr")
@Mapping (source = "locali",target ="local")
@Mapping (source ="tele", target = "tel")
Usuario convertToEntity(UsuarioDto usuarioDto);


}
