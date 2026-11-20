package com.sena.bymajixx.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder 
public class ClienteDtoResponsety extends UsuarioDto{
    private Long id;
    private Byte tipCli;
    private int puntos;
    private String alerg;
}
