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


public class UsuarioDtoResponsety {

    private long id;

    private String nomb;

    private String apell;

    private String corre;

    //Ubicacion

    private String locali;

    private String barri;

}
