package com.sena.bymajixx.ServicesImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.bymajixx.dto.ClienteDto;
import com.sena.bymajixx.dto.ClienteDtoResponsety;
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

        // buscar id de tipocliente base de datos
        TiposCliente tipo = tipoClienteRepository.findById(clienteDto.getTipCli())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de cliente no encontrado"));

        /*
         * // validar localidad
         * Localidad localidad = localidadRepository.findById(clienteDto.getLocali())
         * .orElseThrow(()-> new EntityNotFoundException("Localidad no encontrada"));
         */

        // convierte el dto a entidad
        Cliente cliente = clienteMapper.toEntidad(clienteDto);

        // El id del cliente debe ser nul porque es autoincremental
        cliente.setId(null);

        // Asigna tipoCliente "id"
        cliente.setTipoCliente(tipo);

        // Inicializa los puntos en 0 al crear un nuevo cliente
        cliente.setPuntos(0);

        // Guardar el cliente en la base de datos
        Cliente clienteGuardado = clienteRepository.save(cliente);
        // crear cuenta de autenticación
        // Validar que el nombre de usuario no exista en la base de datos antes de crear
        // la cuenta de autenticación. Esto evita duplicados y asegura que cada cliente
        // tenga un nombre de usuario único para iniciar sesión.
        if (usuarioAuthRepository.existsByUser(clienteDto.getUser())) {
            /*
             * .El IllegalArgumentException es quien activa el segundo metodo de
             * . GlobalExceptionHandler
             */
            throw new IllegalArgumentException("El nombre de usurio ya está registrado");

        }

        UsuarioAuth auth = UsuarioAuth.builder()
                .usuario(clienteGuardado)
                .user(clienteDto.getUser())
                .pass(passwordEncoder.encode(clienteDto.getPassword()))
                .build();

        usuarioAuthRepository.save(auth);

        // buscar el rol de cliente en la base de datos para extraer su ID y
        // asignarlo al usuario creado. Esto asegura que el nuevo cliente tenga los
        // permisos y accesos correspondientes a su rol en el sistema.
        Rol rolCliente = rolRepository.findByNombres("ROLE_CLIENTE")
                .orElseThrow(() -> new EntityNotFoundException(
                        "Rol de cliente no encontrado"));

        // registrar asignación del rol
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

    // consultar todos los clientes
    @Override
    @Transactional(readOnly = true)
    public List<ClienteDtoResponsety> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toDto)
                .toList();
    }

    // consultar cliente por ID
    /*
     * ESte metodo avtiva el GlobalExceptionHandler cuando no exista el usuario por
     * el id buscado
     * el EntityNotFoundException es quien activa el GlobalExceptionHandler
     */
    @Override
    @Transactional(readOnly = true)
    public ClienteDtoResponsety buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID:" + id));
        return clienteMapper.toDto(cliente);
    }

    // Actualizar cliente
    @Override
    @Transactional
    public ClienteDtoResponsety actualizar(Long id, ClienteDto dto) {

        // Validar que el cliente exista en la base de datos antes de intentar
        // actualizarlo. Esto asegura que no se intente modificar un registro
        // inexistente, lo que podría causar errores o inconsistencias en la aplicación.

        Cliente clienteEncontrado = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro cliente con ID:" + id));

        /*
         * //validar ciudad, ni no existe, lanzar excepcion
         * Localidad localidad = localidadRepository.findById(clienteDto.getLocali())
         * .orElseThrow(()-> new EntityNotFoundException("Localidad no encontrada"));
         */

        /*
         * //vlidar tipo de Cliente, si no existe, lanzar excepcion
         * TiposCliente tiposCliente =
         * tipoClienteRepository.findById(clienteDto.getTipCli())
         * .orElseThrow(()->new
         * EntityNotFoundException("Tipo de cliente no encontrado"));
         */

        // Actualizar datos
        // Actualizar los atributos del cliente existente con los valores del DTO
        // recibido.
        // Esto permite modificar la información del cliente en la base de datos según
        // los datos proporcionados
        // Artibutos heredadosdel Usuario

        clienteEncontrado.setNom(dto.getNomb());
        clienteEncontrado.setApe(dto.getApell());
        clienteEncontrado.setCorr(dto.getCorre());
        clienteEncontrado.setLocal(dto.getLocali());
        clienteEncontrado.setUbi(dto.getUbic());
        clienteEncontrado.setTel(dto.getTele());

        // atributos propios de cliente
        clienteEncontrado.setTipoCliente(tipoClienteRepository.findById(dto.getTipCli())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro Tipo de cliente con ID:" + dto.getTipCli())));
        clienteEncontrado.setAler(dto.getAlerg());
        // clienteEncontrado.setPuntos(dto.getPuntos());
        // Los puntos deben modificarse mediante una operación específica, por ejemplo,
        // cuando el cliente realiza una compra o recibe un servicio que acumula puntos.

        Cliente clienteActualizado = clienteRepository.save(clienteEncontrado);
        return clienteMapper.toDto(clienteActualizado);
    }

    // Eliminar cliente
    @Override
    public String eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID:" + id));
        clienteRepository.delete(cliente);
        return "Cliente eliminado con ID:" + id;
    }

}
