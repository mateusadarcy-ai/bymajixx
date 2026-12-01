package com.sena.bymajixx.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@Entity
@Table (name= "usuarios")
@Inheritance (strategy = InheritanceType.JOINED)
@Getter
@Setter
@AllArgsConstructor
@SuperBuilder
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "nombre", nullable = false, length = 60)
    private String nom;

    @Column (name = "apellidos", nullable = false, length = 60)
    private String ape;

    @Column (name = "correo", nullable = false, length = 60)
    private String corr;

    @Column (name = "telefono", nullable = false, length = 20)
    private String tel;

    @Column (name = "barrios", nullable = false, length = 60)
    private String barr;

    @Column (name = "localidades", nullable = false, length = 60)
    private String local;

}
