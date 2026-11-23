package com.sena.bymajixx.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity 
@Table(name = "tipos_trabajador")
@Getter 
@NoArgsConstructor 
public class TiposTrabajador {
    @Id 
    private Byte id;

    @Column (nullable = false, unique = true, length = 50)
    private String nom_TipoTra;

    
}
