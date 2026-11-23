package com.sena.bymajixx.repositoryes;


import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.Trabajador;

public interface TrabajadorRepository extends JpaRepository<Trabajador,  Long> {
    
}
