package com.sena.bymajixx.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Setter  @Getter
@AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder 
public class TrabajadorDto extends UsuarioDto{


    private Byte tipTrab;
    private Integer salario;
    private String estado;
    private String turno;

}
