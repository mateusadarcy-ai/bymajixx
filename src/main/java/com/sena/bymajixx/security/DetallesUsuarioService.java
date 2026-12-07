package com.sena.bymajixx.security;

import java.time.LocalDateTime;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sena.bymajixx.models.auth.UsuarioAuth;
import com.sena.bymajixx.repositoryes.UsuarioAuthRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class DetallesUsuarioService implements UserDetailsService {

    private final UsuarioAuthRepository usuarioAuthRepository;

    @Override
    @Transactional (readOnly = true)
    public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException{
            UsuarioAuth usuarioAuth = usuarioAuthRepository.findByUserWithRolesAndUsuarios(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " ));

                String[] roles = usuarioAuth.getRoles().stream()
                .filter(asignacion ->asignacion != null 
                    && asignacion.isActivo())
                    .map(asignacion ->asignacion.getRol().getNombre())
                    .distinct()
                    .toArray(String[]::new);

            boolean cuentaBloqueada = !usuarioAuth.getBloqueadoHasta() !=null && usuarioAuth.getBloqueadoHasta().isAfter(LocalDateTime.now());
                    return User.builder()
                    .username(usuarioAuth.getUser())
                    .password(usuarioAuth.getPass())
                    .authorities(roles)
                    .disabled(!usuarioAuth.isHabilitado())
                    .accountLocked(cuentaBloqueada)
                    .accountExpired(false)
                    .credentialsExpired(false)
                    .build();

        }
    
}