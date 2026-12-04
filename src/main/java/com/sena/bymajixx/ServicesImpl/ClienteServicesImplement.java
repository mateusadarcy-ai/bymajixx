package com.sena.bymajixx.ServicesImpl;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
import com.sena.bymajixx.exceptions.CustomExceptions.ValidacionMultipleException;
import com.sena.bymajixx.exceptions.RecursoNoEncontradoException;
import com.sena.bymajixx.mappers.ClienteMapper;
import com.sena.bymajixx.models.Cliente;
import com.sena.bymajixx.models.Localidad;
import com.sena.bymajixx.models.TiposCliente;
import com.sena.bymajixx.models.auth.Rol;
import com.sena.bymajixx.models.auth.UsuarioAuth;
import com.sena.bymajixx.models.auth.UsuarioAuthRol;
import com.sena.bymajixx.repositoryes.ClienteRepository;
import com.sena.bymajixx.repositoryes.LocalidadRepository;
import com.sena.bymajixx.repositoryes.RolRepository;
import com.sena.bymajixx.repositoryes.TipoClienteRepository;
import com.sena.bymajixx.repositoryes.UsuarioAuthRepository;
import com.sena.bymajixx.repositoryes.UsuarioAuthRolRepository;
import com.sena.bymajixx.repositoryes.UsuarioRepository;
import com.sena.bymajixx.services.ClienteServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServicesImplement implements ClienteServices {

   private final ClienteRepository clienteRepository;
        private final UsuarioAuthRepository usuarioAuthRepository;
        private final ClienteMapper clienteMapper;
        private final TipoClienteRepository tipoClienteRepository;
        private final PasswordEncoder passwordEncoder;
        private final UsuarioAuthRolRepository usuarioAuthRolRepository;
        private final RolRepository rolRepository;
        private final UsuarioRepository usuarioRepository;
        private final LocalidadRepository localidadRepository;

        @Override
        // garantiza que todas las operaciones de base de datos dentro de un método se
        // ejecuten como una única unidad de trabajo indivisible (todo se guarda o todo
        // se deshace si algo falla).
        // Si ocurre una excepción que provoque rollback, se revierten los cambios
        // realizados dentro de ella.
        // import org.springframework.transaction.annotation.Transactional;
        @Transactional
        public ClienteDtoResponsety guardar(ClienteDto clienteDto) {

                // 1. COLECCIÓN DE ERRORES, para almacenar errores encontrados
                Map<String, String> errores = new LinkedHashMap<>();

                // Variables globales para entidades consultadas

                TiposCliente tipo = null;
                Localidad localidad = null;

                // 1. buscar id de tipocliente en base de datos
                // exception personalizada independiente:
                // uso try permite ejecutar instrucciones que pueden generar excepciones.
                try {
                        tipo = tipoClienteRepository.findById(clienteDto.getTipCli())
                                        .orElseThrow(() -> new RecursoNoEncontradoException(
                                                        "Tipo de cliente no encontrado"));

                }
                // catch: capturar una excepción específica.
                // ex
                catch (RecursoNoEncontradoException ex) {

                        errores.put("tipCli", ex.getMessage());
                }


                // 4. validar localidad, si no existe,
                // lanzar excepción predefinida de Jakarta Persistence
                // La consulta se realiza fuera del try-catch para no
                // confundir fallos de persistencia con errores de validación.
                var localidadConsultada = localidadRepository.findById(clienteDto.getLocali());

                try {

                        localidad = localidadConsultada.orElseThrow(
                                        () -> new EntityNotFoundException(
                                                        "Localidad no encontrada"));

                } catch (EntityNotFoundException ex) {

                        errores.put("localidad", ex.getMessage());
                }

                // 5. Convierte DTO en Entidad
                Cliente cliente = clienteMapper.toEntidad(clienteDto);

                // asigana datos que no se mapena en el mapper
                // El ID del cliente debe ser nul porque es autoincremental
                cliente.setId(null);
                // asigna tipocliente "id"
                cliente.setTipoCliente(tipo);
                // Inicializa los puntos en 0 al crear un nuevo cliente
                cliente.setPuntos(0);
               

                // verifica si existen excepciones antes de guardar
                if (!errores.isEmpty()) {


                        throw new ValidacionMultipleException(errores);
                }

                // 6.guarda cliente en base de datos
                Cliente clienteGuardado = clienteRepository.save(cliente);

                // 7. Crear cuenta de autenticación
                // Validar que el nombre de usuario no exista en la base de datos antes de crear
                // la cuenta de autenticación. Esto evita duplicados y asegura que cada cliente
                // tenga un nombre de usuario único para iniciar sesión.

                if (usuarioAuthRepository.existsByUser(
                                clienteDto.getUser())) {

                        errores.put(
                                        "user",
                                        "El nombre y apellido del usuario ya está registrado");
                }
                UsuarioAuth auth = UsuarioAuth.builder()
                                .usuario(clienteGuardado)
                                .user(clienteDto.getUser())
                                .pass(passwordEncoder.encode(clienteDto.getPassword()))
                                .build();

                usuarioAuthRepository.save(auth);

                // 8. Buscar el rol de cliente en la base de datos para extraer su ID y
                // asignarlo al usuario creado. Esto asegura que el nuevo cliente tenga los
                // permisos y accesos correspondientes a su rol en el sistema.
                Rol rolCliente = rolRepository.findByNombres("ROLE_CLIENTE")
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Rol de cliente no encontrado"));

                // Excepción personalizada anidada
                // verificar excepciones de cliente apra una sola respuestas

                // 9. Registrar asignación del rol
                UsuarioAuthRol asignacion = UsuarioAuthRol.builder()
                                .usuarioAuth(auth)
                                .rol(rolCliente)
                                .activo(true)
                                .fechaAsignacion(LocalDateTime.now())
                                .observacion("Rol asignado automáticamente al registrar el cliente")
                                .build();

                usuarioAuthRolRepository.save(asignacion);

                return clienteMapper.toDto(clienteGuardado);

        }

        // Consultar todos los clientes
        @Override
        @Transactional(readOnly = true)
        public List<ClienteDtoResponsety> listarTodos() {
                return clienteRepository.findAll()
                                .stream()
                                .map(clienteMapper::toDto)
                                .toList();
        }

        // Consulta cliente por ID
        /*
         * ESte metodo avtiva el GlobalExceptionHandler cuando no exista el usuario por
         * el id buscado
         * el EntityNotFoundException es quien activa el GlobalExceptionHandler
         */
        @Override
        @Transactional(readOnly = true)
        public ClienteDtoResponsety buscarPorId(Long id) {

                Cliente cliente = clienteRepository.findById(id)
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "No se encontro usuario con id: " + id));

                return clienteMapper.toDto(cliente);
        }

        // Actualizar Cliente
        @Override
        @Transactional
        public ClienteDtoResponsety actualizar(Long id, ClienteDto clienteDto) {

                // Validar que el cliente exista en la base de datos antes de intentar
                // actualizarlo. Esto asegura que no se intente modificar un registro
                // inexistente, lo que podría causar errores o inconsistencias en la aplicación.
                Cliente clienteExsistente = clienteRepository.findById(id)
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "No se encontro el cliente con ID: " + id));

                // validar ciudad, si no existe, lanzar excepción
                Localidad ciudad = localidadRepository.findById(clienteDto.getLocali())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Ciudad no encontrada"));
                // validar tipo de Cliente, si no existe, lanzar excepción
                TiposCliente tipoCliente = tipoClienteRepository.findById(clienteDto.getTipCli())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Tipo de cliente no encontrado"));

                // Actualizar los atributos del cliente existente con los valores del DTO
                // recibido.
                // Esto permite modificar la información del cliente en la base de datos según
                // los datos proporcionados
                // Artibutos heredadosdel Usuario
                clienteExsistente.setNom(clienteDto.getNomb());
                clienteExsistente.setApe(clienteDto.getApell());
                clienteExsistente.setBarr(clienteDto.getBarri());
                clienteExsistente.setTel(clienteDto.getTele());
                clienteExsistente.setLocal(clienteDto.getLocali());

                // Atributos propios del Cliente
                clienteExsistente.setTipoCliente(tipoCliente);
                // clienteExistente.setPuntos(clienteDto.getPts());
                // Los puntos deben modificarse mediante una operación específica, por ejemplo,
                // cuando el cliente realiza una compra o recibe un servicio que acumula puntos.

                Cliente clienteActualizado = clienteRepository.save(clienteExsistente);

                return clienteMapper.toDto(clienteActualizado);
        }

        // Eliminar Cliente
        @Override
        @Transactional
        public Void eliminar(Long id) {
                if (!clienteRepository.existsById(id)) {
                        throw new EntityNotFoundException(
                                        "No se encontro usuario con id: " + id);
                }

                clienteRepository.deleteById(id);
                return null;
        }
}


