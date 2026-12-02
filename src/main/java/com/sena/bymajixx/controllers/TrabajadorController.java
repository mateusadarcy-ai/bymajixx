package com.sena.bymajixx.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.TrabajadorDto;
import com.sena.bymajixx.dto.TrabajadorDtoRespose;
import com.sena.bymajixx.services.TrabajadorServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("api/trabajadores")
@RequiredArgsConstructor
public class TrabajadorController {

    private final TrabajadorServices trabajadorServices;

    @PostMapping("/crear")
    public ResponseEntity <TrabajadorDtoRespose> guardar(@Valid @RequestBody TrabajadorDto trabajadorDto) {
        
        TrabajadorDtoRespose trabajadorGuardado = trabajadorServices.guardar(trabajadorDto);
        
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(trabajadorGuardado);
    
    }

    @GetMapping ("/todos")
    public ResponseEntity<List<TrabajadorDtoRespose>> Listartodos(){
        return ResponseEntity.ok(trabajadorServices.Listartodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrabajadorDtoRespose> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(trabajadorServices.buscarPorId(id));
    }

    @GetMapping("/trab")
    public ResponseEntity <TrabajadorDtoRespose> buscarPorId(@RequestBody TrabajadorDto trabajadorDto){
        Long id = trabajadorDto.getId();
        return ResponseEntity.ok(trabajadorServices.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrabajadorDtoRespose> actualizar(@Valid @PathVariable Long id,@RequestBody TrabajadorDto trabajadorDto){ 
        TrabajadorDtoRespose trabajadorActualizado = trabajadorServices.actualizar(id, trabajadorDto);
        return ResponseEntity.ok(trabajadorActualizado);
    }

    @PutMapping("/trab")
    public ResponseEntity<TrabajadorDtoRespose> actualizar(@Valid @RequestBody TrabajadorDto trabajadorDto){
        Long id = trabajadorDto.getId();
        TrabajadorDtoRespose trabajadorActualizado = trabajadorServices.actualizar(id, trabajadorDto);
        return ResponseEntity.ok(trabajadorActualizado);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable("id") Long id){
        trabajadorServices.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Trabajador eliminado correctamente"));
    }
    
}