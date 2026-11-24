package com.sena.bymajixx.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    // nomb no puede ser nulo ni vacio, debe tener 2 y 60 caracteres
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


    //tipoDoc no puede ser nulo
    @NotNull (message = "El tipo de documento es obligatorio")
    private Byte tipoDoc;

    //numDoc no puede ser nulo y debe ser positivo
    @NotNull (message = "El tipo de documento es obligatorio")
    private  Byte numDoc;

    //credenciales para el registro
    @NotBlank (message = "El nombre de usuarios es obligatorio")
    //El user debe ser un correo electronico valido
    @Email (message = "El formato del correo electronico no es valido")
    @Size (max = 80, message = "El usuario no puede superar los 80 caracteres")
    private String user;

    @NotBlank (message = "La contraseña es obligatoria")
    // la propiedad password no incluira en la serializacion JSON de salida, pero
    // si se permitira en la deserializacion JSON de entrada
    @JsonProperty (access = JsonProperty.Access.WRITE_ONLY)
    @Size (min = 8, max = 20, message = "La contraseña debe tener 8y 20 caracteres")
    private String password;


}

