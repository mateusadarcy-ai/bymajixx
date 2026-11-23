package com.sena.bymajixx.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@Entity 
@Table (name = "clientes")
@PrimaryKeyJoinColumn (name = "id_usuario")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Cliente extends Usuario {

    //@Enumerated (EnumType.ORDINAL) //para guardar el valor en la base de datos como un número entero

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_cliente", nullable = false)
    private TiposCliente tipoCliente;

    @Column (name = "puntos")
    private Integer puntos;

    @Column (name = "alergias")
    private String aler;
}



