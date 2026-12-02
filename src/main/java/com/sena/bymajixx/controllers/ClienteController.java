package com.sena.bymajixx.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
import com.sena.bymajixx.exceptions.ApiErrorResponse;
import com.sena.bymajixx.services.ClienteServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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

// Agrupa las operaciones del controlador en Swagger para la gestión de clientes
// del sistema veterinario
// las agrupa bajo el nombre "Clientes" y proporciona una descripción general de
// las operaciones disponibles.
@Tag(name = "Clientes", description = "Operaciones para la gestión de clientes "
        + "del sistema veterinario")
public class ClienteController {

    private final ClienteServices clienteServices;

    //Registrar nuevo cliente
    // ==================================================
    // uso de @Valid para validar los datos de entrada del cliente en el cuerpo de
    // la solicitud HTTP. Si los datos no cumplen con las restricciones definidas en
    // la clase ClienteDto, se generará una excepción de validación y se devolverá
    // un error al cliente.

    @Operation(summary = "Registrar un nuevo cliente", description = """
            Permite registrar un cliente en el sistema de agendamiento.

            Valida la existencia del tipo de cliente y localidad.

            Verifica que el nombre de usuario y correo no se 
            encuentren registrados.

            Crea la cuenta de autenticación y asigna
            automáticamente el rol ROLE_CLIENTE.

            En caso de encontrar múltiples errores de validación,
            estos se retornan en una única respuesta.
            """)

       @ApiResponses(value = {

            @ApiResponse(responseCode = "201", description = "Cliente registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDtoResponsety.class))),

            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),

            @ApiResponse(responseCode = "422", description = "Errores encontrados durante la validación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),

            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })  
    @PostMapping
    public ResponseEntity<ClienteDtoResponsety> guardar (@Valid @RequestBody ClienteDto clienteDto){
        ClienteDtoResponsety clienteGuardado = clienteServices.guardar(clienteDto);
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(clienteGuardado);
    }

//listar clientes

        @Operation(summary = "Listar todos los clientes", description = """
            Retorna una colección con todos los clientes
            registrados en el sistema de agendamiento.

            Si no existen clientes registrados, retorna
            una colección vacía.
            """)
    @ApiResponses(value = {

            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ClienteDtoResponsety.class)))),

            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<ClienteDtoResponsety>> listar() {
        return ResponseEntity.ok(clienteServices.listarTodos());
    }


//consultar un cliente por su ID

        @Operation(summary = "Consultar cliente por ID", description = """
            Permite consultar la información de un cliente
            mediante su identificador único.

            El identificador se recibe como parámetro
            de ruta en la URL.
            """)
            @ApiResponses(value = {

            @ApiResponse(responseCode = "200", description = "Cliente encontrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDtoResponsety.class))),

            @ApiResponse(responseCode = "400", description = "Formato del identificador inválido"),

            @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),

            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDtoResponsety> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteServices.buscarPorId(id));
    }
//consultar por post

        @Operation(summary = "Consultar cliente mediante el cuerpo de la solicitud", description = """
            Permite consultar un cliente enviando su
            identificador dentro de un objeto JSON.

            A diferencia de la consulta mediante GET,
            el identificador se recibe en el cuerpo
            de la solicitud HTTP.
            """)
    @ApiResponses(value = {

            @ApiResponse(responseCode = "200", description = "Cliente encontrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDtoResponsety.class))),

            @ApiResponse(responseCode = "400", description = "Solicitud o identificador inválido"),

            @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),

            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/buscar")
    public ResponseEntity<ClienteDtoResponsety> buscarPorIdPost(@RequestBody ClienteDto Dto) {
        ClienteDtoResponsety encontrado = clienteServices.buscarPorId(Dto.getId());
        return ResponseEntity.ok(encontrado);
    }


//actualizar
        @Operation(summary = "Actualizar información de un cliente", description = """
            Permite actualizar la información de un cliente
            previamente registrado.

            El identificador se recibe mediante la URL
            y los datos mediante el cuerpo de la solicitud.
            """)
    @ApiResponses(value = {

            @ApiResponse(responseCode = "200", description = "Cliente actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDtoResponsety.class))),

            @ApiResponse(responseCode = "400", description = "Solicitud o identificador inválido"),

            @ApiResponse(responseCode = "404", description = "Cliente o recurso relacionado no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),

            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDtoResponsety> actualizar(
        @PathVariable Long id,
        @RequestBody ClienteDto dto) {

        ClienteDtoResponsety clienteActualizado = clienteServices.actualizar(
        id, dto);
        return ResponseEntity.ok(clienteActualizado);
    }

//eliminar
    @Operation(summary = "Eliminar un cliente", description = """
            Permite eliminar físicamente un cliente
            mediante su identificador único.

            Si la operación se realiza correctamente,
            no retorna contenido en el cuerpo de la respuesta.
            """)
    @ApiResponses(value = {

            @ApiResponse(responseCode = "204", description = "Cliente eliminado correctamente", content = @Content),

            @ApiResponse(responseCode = "400", description = "Formato del identificador inválido"),

            @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),

            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        String mensaje = clienteServices.eliminar(id);
        return ResponseEntity.ok(mensaje);
    }
    
}
