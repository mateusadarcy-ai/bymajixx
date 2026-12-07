package com.sena.bymajixx.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration 
public class PasswordConfig {

     // CONFIGURACIÓN DEL CODIFICADOR DE CONTRASEÑAS

    // Registrar el codificador de contraseñas como un Bean
    // administrado por el contenedor de Spring.

    @Bean
    public PasswordEncoder passwordEncoder() {

        // Utilizar BCrypt como algoritmo para generar
        // y verificar los hashes de las contraseñas.

        return new BCryptPasswordEncoder();
    }

}
