package com.sena.bymajixx.dto;

import com.sena.bymajixx.models.TiposTrabajador;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


 @Setter @Getter 
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
public class TrabajadorDtoRespose extends UsuarioDto{

    private String tipTrab;
    private Integer salario;
    private String estado;
    private String turno;

}
