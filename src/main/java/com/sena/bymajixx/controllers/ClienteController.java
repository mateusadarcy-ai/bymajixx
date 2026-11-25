package com.sena.bymajixx.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
import com.sena.bymajixx.services.ClienteServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping ("api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteServices clienteServices;

    //Registrar nuevo cliente
    @PostMapping
    public ResponseEntity<ClienteDtoResponsety> guardar (@Valid @RequestBody ClienteDto clienteDto){
        ClienteDtoResponsety clienteGuardado = clienteServices.guardar(clienteDto);
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(clienteGuardado);
    }
//listar clientes
    @GetMapping
    public ResponseEntity<List<ClienteDtoResponsety>> listar() {
        return ResponseEntity.ok(clienteServices.listarTodos());
    }
//consultar un cliente por su ID
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDtoResponsety> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteServices.buscarPorId(id));
    }
//consultar por post
    @PostMapping("/buscar")
    public ResponseEntity<ClienteDtoResponsety> buscarPorIdPost(@RequestBody ClienteDto Dto) {
        ClienteDtoResponsety encontrado = clienteServices.buscarPorId(Dto.getId());
        return ResponseEntity.ok(encontrado);
    }
//actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDtoResponsety> actualizar(
        @PathVariable Long id,
        @RequestBody ClienteDto dto) {

        ClienteDtoResponsety clienteActualizado = clienteServices.actualizar(
        id, dto);
        return ResponseEntity.ok(clienteActualizado);
    }
//Consultar por post
    @PostMapping("/actualizar")
    public ResponseEntity<ClienteDtoResponsety> updatePost(
        @RequestBody ClienteDto dto) {
            long id = dto.getId();
            ClienteDtoResponsety clienteActualizado = clienteServices.actualizar(id, dto);
            return ResponseEntity.ok(clienteActualizado);
    }
//eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        String mensaje = clienteServices.eliminar(id);
        return ResponseEntity.ok(mensaje);
    }
    
}
