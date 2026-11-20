package com.sena.bymajixx.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@ToString
@Getter  @Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class UsuarioDto {
    private Long Id;

    @NotBlank (message = "El nombre no puede estar vacio")
    @Size (min = 2, max = 60, message="El nombre debe tener entre 2 y 60 caracteres"
    )
    private String nomb;

    @NotBlank (message = "El apellido no puede estar vacio")
    @Size (min = 2, max = 60, message="El apellido debe tener entre 2 y 60 caracteres"
    )
    private String apell;

    @NotBlank (message = "El correo no puede estar vacio")
    @Size (min = 2, max = 60, message="El correo debe tener entre 2 y 60 caracteres"
    )
    private String corre;

    @Size (min = 5, max = 120, message = "La ubicacion debe de tener entre 5 y 120 caracteres")
    private String ubic;

    @NotBlank (message = "La localidad no puede estar vacia")
    @Size (min =2, max = 30, message = " La localidad debe de tener entre 2 y 30 caracteres")
    private String locali;

    @Pattern (regexp ="^[0-9 + \\ -]+$")
    private String tele;
}

