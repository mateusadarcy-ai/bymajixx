package com.sena.bymajixx.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration

// Información general de la API REST
@OpenAPIDefinition(info = @Info( title = "API REST - Sistema de Gestión de Agendamiento de Citas",
                        description = """
                                                API REST para la gestión de clientes,
                                                trabajadores y usuarios del sistema de agendamiento.

                                                Implementa autenticación mediante JWT y
                                                autorización basada en roles utilizando
                                                Spring Security.
                                                """,
                         version = "1.0.0", contact = @Contact(name = "Equipo de Desarrollo ADSO")),

        // Establecer JWT como requisito de seguridad global
        security = {@SecurityRequirement(name = "bearerAuth")
        })

// Definir el esquema de autenticación Bearer JWT
@SecurityScheme(name = "bearerAuth",description = """
                                Autenticación mediante token JWT.

                                Inicie sesión utilizando el endpoint /auth/login,
                                copie el token generado e introdúzcalo en el
                                botón Authorize de Swagger.
                                """,
                type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")

public class OpenApiConfig {

}
