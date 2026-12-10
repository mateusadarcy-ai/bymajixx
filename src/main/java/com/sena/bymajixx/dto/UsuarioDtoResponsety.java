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

    private Long id;

    private String nomb;

    private String apell;

    private String direc;

    private String tele;

    // Ubicación
    private String barri;

    private String locali;

}
