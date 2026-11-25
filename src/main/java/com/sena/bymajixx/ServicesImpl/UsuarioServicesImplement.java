package com.sena.bymajixx.ServicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.bymajixx.dto.UsuarioDto;
import com.sena.bymajixx.mappers.UsuarioMapper;
import com.sena.bymajixx.models.Usuario;
import com.sena.bymajixx.models.auth.UsuarioAuth;
import com.sena.bymajixx.repositoryes.UsuarioRepository;
import com.sena.bymajixx.services.UsuarioServices;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServicesImplement implements UsuarioServices {

    //Inyeccion de dependencias mediante constructor, gracias a la anotacion
    //@RequiredArgsConstructor de Lombok

    private final UsuarioRepository usuarioRepository;
    private final UsuarioAuthRepository UsuarioAuthRepository;
    private final TipoDocumentoRepository TipoDocumentoRepository;
    private final UsuarioMapper usuarioMapper;

     /*
     * Inyección de PasswordEncoder para encriptar contraseñas
     * PasswordEncoder es una interfaz de Spring Security que proporciona métodos
     * para encriptar y verificar contraseñas. Se utiliza para proteger las
     * contraseñas de los usuarios antes de almacenarlas en la base de datos.
     * la dependencia necesaria para usar PasswordEncoder se encuentra en el archivo
     * pom.xml, donde se incluye la dependencia de Spring Security. Esta dependencia
     * proporciona la implementación de PasswordEncoder y otras funcionalidades de
     * seguridad.
     * revisar el archivo pom.xml para asegurarse de que la dependencia de Spring
     * Security esté incluida en el proyecto.
     */


    private final PasswordEnconder PasswordEnconder;
    // Guardar o crear Usuario

    @Override

    /*
     * Transactional garantiza que todas las operaciones de base de datos dentro de
     * un método se ejecuten como una única unidad de trabajo indivisible (todo se
     *  guarda o todo
     * se deshace si algo falla). Si ocurre una excepción que provoque rollback, se
     * revierten los cambios realizados dentro de ella.
     * import org.springframework.transaction.annotation.Transactional;
     */

    @Transactional
    public UsuarioDto guardar(UsuarioDto usuarioDto) {

        //1. Validar que el username no existia
        if (UsuarioAuthRepository.existsByUser(usuarioDto.getUser())) {
            throw new  IllegalArgumentException(
                "El user de usuario ya se encuentra registrado");

        }
        // 2. Validar que el tipo de documento exisa
        TipoDocumento tipoDocumento = tipoDocumentoRepository
        .findById(usuarioDto.getTipoDoc())
        .orElseThrow(() -> new EntityNotFoundException(
            "Tipo de documento no encontrado"));

         // 3.Validar que el documento no este registrado
        if (usuarioRepository.existsByTipoDocAndNumDoc(
            tipoDocumento, usuarioDto.getNumDoc())) {

                throw new IllegalArgumentException(
                    "El documento ya se encuentra regustrado");
    }
    // 4. Convertir DTO a entidad Usuario

    Usuario usuario = usuarioMapper.convierteEntidad(usuarioDto);

    usuario.setId(null);
    usuario.setTipoDoc(tipoDocumento);

    //5. Guardar Usuario
    Usuario usuarioGuardado = usuarioRepository.save(usuario);

    //6. Crear las credenciales de autenticacion
    UsuarioAuth UsuarioAuth = UsuarioAuth.builder()
    .usuario(usuarioGuardado)
    .user(usuarioDto.getUser())
     // Encriptar la contraseña antes de guardarla
                // uso de passwordEncoder para encriptar la contraseña antes de guardarla en la
                // base de datos. Esto es una buena práctica de seguridad para proteger las
                // contraseñas de los usuarios.
                // mediante metodo encode() de PasswordEncoder, que aplica un algoritmo de
                // hashing a la contraseña proporcionada. El resultado es una versión encriptada
                // de la contraseña que se almacena en la base de datos en lugar de la
                // contraseña en texto plano.

                .pass(passwordEncoder.encode(usuarioDto.getPassword()))
                .habilitado(true)
                .build();
    // 7. Guardar credenciales
    UsuarioAuthRepository.save(UsuarioAuth);

    // 8. Retornar informacion del usuario
    return  usuarioMapper.convierteDto(usuarioGuardado);
    }
    // Listar todos los Usuarios
    @Override
     // el readOnly = true indica que la transacción es de solo lectura, lo que
    // significa que no se realizarán cambios en la base de datos durante la
    // ejecución del método. Esto puede mejorar el rendimiento y la eficiencia de la
    // consulta.
    @Transactional(readOnly = true)
    public List<UsuarioDto> listarTodos() {
        return usuarioRepository.findAll()
        .stream()
        .map(usuarioMapper:: convierteDto)
        .toList();
    }


    @Override
    public UsuarioDto guardar(UsuarioDto usuarioDto){
        Usuario usuario = usuarioMapper.convertToEntity(usuarioDto);
        usuario.setId(null);
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return usuarioMapper.convierteDto(usuarioGuardado);
    }
    public List<UsuarioDto> listarTodos(){
        return usuarioRepository.findAll()
        .stream()
        .map(usuarioMapper::convierteDto)
        .toList();
    }

    @Override
    public UsuarioDto buscarPorId(Long id){
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(()-> new EntityNotFoundException(
                "Usuario no encontrado con ID:" + id));
        return usuarioMapper.convierteDto(usuario);
    }

    //Actualizar usuario
    @Override
    public UsuarioDto actualizar(Long id, UsuarioDto usuarioDto){
        Usuario usuarioEncontrado = usuarioRepository.findById(id)
            .orElseThrow(()-> new EntityNotFoundException("No encontrado usuario con ID:" + id));

            //Actualizar datos
            usuarioEncontrado.setNom(usuarioDto.getNomb());
            usuarioEncontrado.setApe(usuarioDto.getApell());
            usuarioEncontrado.setCorr(usuarioDto.getCorre());
            usuarioEncontrado.setLocal(usuarioDto.getLocali());
            usuarioEncontrado.setUbi(usuarioDto.getUbic());
            usuarioEncontrado.setTel(usuarioDto.getTele());

            Usuario usuarioActualizado = usuarioRepository.save(usuarioEncontrado);
            return  usuarioMapper.convierteDto(usuarioActualizado);
    }

    //Eliminar usuario
    @Override
    @Transactional
    public void  eliminar(Long id){

        if (! usuarioRepository.existsById(id)) {
            throw new EntityNotFoundException(
                "Usuario con :" + id + "No encontrado");
        }
        usuarioRepository.deleteById(id);
    }
}


