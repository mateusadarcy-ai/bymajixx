package com.sena.bymajixx.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
import com.sena.bymajixx.exceptions.ApiErrorResponse;
import com.sena.bymajixx.services.ClienteServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Tag(name = "Cliente", description = "Controlador para la gestión de clientes" + " del sistema de agendamiento de citas")
public class ClienteController {

    private final ClienteServices cliser;

// 1. REGISTRAR CLIENTE
        
        // uso de @Valid para validar los datos de entrada del cliente en el cuerpo de
        // la solicitud HTTP. Si los datos no cumplen con las restricciones definidas en
        // la clase ClienteDto, se generará una excepción de validación y se devolverá
        // un error al cliente.
    @Operation(summary = "Registrar un nuevo cliente", description = """
                        Permite registrar un cliente en el sistema de agendamiento.

                        Valida la existencia del tipo de cliente y su localidad asociada. Si no existen, se retornará un error.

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

        // El registro de clientes es una operación pública
        @SecurityRequirements
        @PostMapping("/crear")
        public ResponseEntity<ClienteDtoResponsety> saveCli(
                        @Valid @RequestBody ClienteDto dto) {

                ClienteDtoResponsety clisave = cliser.guardar(dto);

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(clisave);
        }

// 2. CONSULTAR TODOS LOS CLIENTES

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
        public ResponseEntity<List<ClienteDtoResponsety>> todosCli() {

                return ResponseEntity.ok(cliser.listarTodos());
        }

// 3. CONSULTAR CLIENTE POR ID MEDIANTE URL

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
        public ResponseEntity<ClienteDtoResponsety> cliporId(

                        @Parameter(description = "Identificador único del cliente", example = "1", required = true) @PathVariable Long id) {

                return ResponseEntity.ok(cliser.buscarPorId(id));
        }

// 4. CONSULTAR CLIENTE POR ID MEDIANTE REQUEST BODY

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
        public ResponseEntity<ClienteDtoResponsety> cliporId(
                        @RequestBody ClienteDto dto) {

                return ResponseEntity.ok(
                                cliser.buscarPorId(dto.getId()));
        }


// 5. ACTUALIZAR CLIENTE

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
        public ResponseEntity<ClienteDtoResponsety> updateCli(

                        @Parameter(description = "Identificador del cliente a actualizar", example = "1", required = true) @Valid @PathVariable Long id,

                        @RequestBody ClienteDto dto) {

                ClienteDtoResponsety clienteActualizado = cliser.actualizar(id, dto);

                return ResponseEntity.ok(clienteActualizado);
        }

// 6. ELIMINAR CLIENTE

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
        public ResponseEntity<Void> eliminar(

                        @Parameter(description = "Identificador del cliente a eliminar", example = "1", required = true) @PathVariable long id) {

                cliser.eliminar(id);

                return ResponseEntity.noContent().build();
        }

}
