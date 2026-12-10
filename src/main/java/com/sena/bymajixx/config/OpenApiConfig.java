package com.sena.bymajixx.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@OpenAPIDefinition(info = @Info(title = "API REST - Sistema de agendamiendo", description = "API REST para la gestión de clientes, "
        + "trabajadores y usuarios del sistema.", version = "1.0.0", contact = @Contact(name = "Equipo de Desarrollo ADSO")),
//Establecer JWTcomo requisito de seguridad global 
        security = { @SecurityRequirement(name = "bearerAuth")})

//Definir esquema de autenticación Bearer JWT
@SecurityScheme 
        (name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")
public class OpenApiConfig {

}
