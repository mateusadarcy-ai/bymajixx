package com.sena.bymajixx.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.bymajixx.dto.TrabajadorDto;
import com.sena.bymajixx.dto.TrabajadorDtoRespose;
import com.sena.bymajixx.models.Trabajador;


@Mapper (componentModel = "spring")
public interface TrabajadorMapper {
//entidad a dto
@Mapping (source = "nom", target ="nomb")
@Mapping (source = "ape", target ="apell")
@Mapping (source = "corr", target ="corre")
@Mapping (source = "barr", target ="barri")
@Mapping (source = "local", target ="locali")
@Mapping (source = "tel", target ="tele")
@Mapping (source = "tiposTrabajador.nom_TipoTra", target ="tipTrab")
@Mapping (source = "salario", target ="salario")
@Mapping (source = "estado", target ="estado")
@Mapping (source = "turno", target ="turno")
//@Mapping(source = "barrio.nombre", target = "nombreBarrio")

TrabajadorDtoRespose convierteDto (Trabajador trabajador);

//dto a entidad
@Mapping (source = "nomb", target = "nom")
@Mapping (source = "apell", target = "ape")
@Mapping (source = "corre", target = "corr")
@Mapping (source = "barri", target = "barr")
@Mapping (source = "locali", target = "local")
@Mapping (source = "tele", target = "tel")
@Mapping (source = "salario", target = "salario")
@Mapping (source = "estado", target = "estado")
@Mapping (source = "turno", target = "turno")
@Mapping (target = "tiposTrabajador", ignore = true)
Trabajador convertToEntity (TrabajadorDto trabajadorDto);


}
