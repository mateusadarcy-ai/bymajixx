package com.sena.bymajixx.models;

import java.util.Optional;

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


@Entity
@Table(name = "trabajadores")
@PrimaryKeyJoinColumn (name ="trabajador_id")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@lombok.experimental.SuperBuilder

public class Trabajador extends Usuario{
    
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "cargo", nullable = false)
    private TiposTrabajador tiposTrabajador;

    private Integer salario;

    private String estado;

    private String turno;

}
