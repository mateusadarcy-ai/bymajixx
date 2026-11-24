package com.sena.bymajixx.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.UsuarioDto;
import com.sena.bymajixx.services.UsuarioServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioServices usuarioServices;

    //registrar un nuevo usuario
    @PostMapping
    public ResponseEntity<UsuarioDto> guardar (@Valid @RequestBody  UsuarioDto usuarioDto) {
        UsuarioDto usuarioGuardado = usuarioServices.guardar(usuarioDto);
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(usuarioGuardado);
    }
    //Listar usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listarTodos(){
        return ResponseEntity.ok(usuarioServices.listarTodos());
    }
    //Consultar un usuario por su Id
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto> consultaId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServices.buscarPorId(id));
    }
    //Consultar por post
    @PostMapping("/buscar")
    public ResponseEntity<UsuarioDto> consultaIdpost (@RequestBody UsuarioDto Dto) {
        UsuarioDto encontrado = usuarioServices.buscarPorId(Dto.getId());
        return ResponseEntity.ok(encontrado);
    }
    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDto> update(@PathVariable Long id, @RequestBody UsuarioDto dto) {
        UsuarioDto usuarioActualizado = usuarioServices.actualizar(id, dto);
        return ResponseEntity.ok(usuarioActualizado);


    }

    //Actualizar ocultando ID
    @PutMapping ("/actualizar")
    public ResponseEntity<UsuarioDto> update2(
        @RequestBody UsuarioDto dto) {
            Long id = dto.getId();
            UsuarioDto usuarioActualizado =usuarioServices.actualizar(id, dto);

            return ResponseEntity.ok(usuarioActualizado);
        }
    //consultar por post
    @PostMapping("/actualizar")
    public ResponseEntity<UsuarioDto> updatePost(@RequestBody UsuarioDto dto) {
        Long id = dto.getId();
        UsuarioDto usuarioActualizado = usuarioServices.actualizar(id, dto);
        return ResponseEntity.ok(usuarioActualizado);
    }
    //Eliminar usuario
    @DeleteMapping ("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id){
        String mensaje = usuarioServices.eliminar(id);
        return ResponseEntity.ok(mensaje);
    }

}
