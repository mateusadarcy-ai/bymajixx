package com.sena.bymajixx.models;


import com.sena.bymajixx.models.auth.Rol;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tipos_trabajador")
@Getter
@NoArgsConstructor
public class TiposTrabajador {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Byte id;

    @Column (nullable = false, unique = true)
    private String nom_TipoTra;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "rol_id", nullable = false)
    private Rol rol;

    
}
