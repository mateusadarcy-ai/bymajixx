package com.sena.bymajixx.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.TrabajadorDto;
import com.sena.bymajixx.dto.TrabajadorDtoRespose;
import com.sena.bymajixx.services.TrabajadorServices;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController 
@RequestMapping ("api/trabajadores")
@RequiredArgsConstructor 
public class TrabajadorController {
    private final TrabajadorServices trabajadorServices;

    @PostMapping
    public ResponseEntity<TrabajadorDtoRespose> guardar(@RequestBody TrabajadorDto trabajadorDto) {
        TrabajadorDtoRespose trabajadorGuardado =trabajadorServices.guardar(trabajadorDto);

        
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(trabajadorGuardado);
    }

    @GetMapping("/todos")
    public ResponseEntity <List<TrabajadorDtoRespose>>Listar(){
        return ResponseEntity.ok(trabajadorServices.Listartodos());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TrabajadorDtoRespose>consultaId(@PathVariable Long id) {
        return ResponseEntity.ok(trabajadorServices.buscarPorId(id));
    }
    
    @PostMapping ("/buscar")
    public ResponseEntity<TrabajadorDtoRespose>consultaId(@RequestBody TrabajadorDto dto){
        TrabajadorDtoRespose encontrado = trabajadorServices.buscarPorId(dto.getId());
        return ResponseEntity.ok(encontrado);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<TrabajadorDtoRespose> actualizar(@PathVariable Long id, @RequestBody TrabajadorDto trabajadorDto){
        TrabajadorDtoRespose trabajadoActualizado = trabajadorServices.actualizar(id, trabajadorDto);
        return ResponseEntity.ok(trabajadoActualizado);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id){
        String mensaje =trabajadorServices.eliminar(id);
        return ResponseEntity.ok(mensaje);
    }
}
