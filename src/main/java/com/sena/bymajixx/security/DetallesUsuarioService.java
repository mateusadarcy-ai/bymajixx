package com.sena.bymajixx.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.sena.bymajixx.models.auth.UsuarioAuth;
import com.sena.bymajixx.repositoryes.UsuarioAuthRepository;

public class DetallesUsuarioService implements UserDetailsService {

    private final UsuarioAuthRepository usuarioAuthRepository;
    public DetallesUsuarioService(UsuarioAuthRepository usuarioAuthRepository) {
        this.usuarioAuthRepository = usuarioAuthRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        UsuarioAuth usuarioAuth = usuarioAuthRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con username: " + username));

        return User.builder()
                .username(usuarioAuth.getUsername())
                .password(usuarioAuth.getPassword())
                
                .build();
    }
}
