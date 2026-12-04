package com.sena.bymajixx.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(info = @Info(title = "API REST - Sistema de agendamiendo", description = "API REST para la gestión de clientes, "
        + "trabajadores y usuarios del sistema.", version = "1.0.0", contact = @Contact(name = "Equipo de Desarrollo ADSO")))
public class OpenApiConfig {

}
