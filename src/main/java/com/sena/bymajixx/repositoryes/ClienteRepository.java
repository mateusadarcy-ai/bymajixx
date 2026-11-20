package com.sena.bymajixx.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.bymajixx.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
