package com.sena.bymajixx.security;

import java.util.List;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import io.swagger.v3.oas.models.PathItem.HttpMethod;
import jakarta.servlet.DispatcherType;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

     // Servicio encargado de consultar usuarios y roles
        private final DetallesUsuarioService detallesUsuarioService;

        // Componente encargado de verificar las contraseñas
        private final PasswordEncoder passwordEncoder;

        // Filtro encargado de procesar los JWT
        private final JwtFilter jwtFilter;

        // Manejador de errores de autenticación
        private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

        // Manejador de errores de autorización
        private final JwtAccesDeniedHandler jwtAccessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
        http

        .cors(cors -> cors .configurationSource(corsConfigurationSource()))

        .csrf(csrf -> csrf.disable())

        //Desactivar CSRF para autenticacion Bearer
        .csrf(csrf -> csrf.disable())

        // Desactivar formulario de inicio de sesión
        .formLogin(form -> form.disable())

         // Desactivar autenticación HTTP
        .httpBasic(basic -> basic.disable())

        // Desactivar cierre de sesión basado en sesión HTTP
        .logout(logout -> logout.disable())

        // No utilizar sesiones HTTP para la autenticación
        .sessionManagement(session -> session
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

        // Configurar los manejadores de excepciones
        .exceptionHandling(excepciones -> excepciones

        .authenticationEntryPoint(jwtAuthenticationEntryPoint)

        .accessDeniedHandler(jwtAccessDeniedHandler))

        //Registrar el proveedor de autenticación
        .authenticationProvider(authenticationProvider())

        //REGLAS DE AUTORIZACION

        .authorizeHttpRequests(auth -> auth)


        //Permitir el procesamiento interno de errores
        .dispatcherTypeMatchers(DispatcherType.ERROR)
        .permitAll()

        //DOCUMENTACION SWAGGER

        .requestMarchers(
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/v3/api-docs",
            "/v3/api-docs/**",
            "/v3/api-docs.yaml")

            .permiAll()

        // RUTAS PUBLICAS

        .requestMatchers(
            HttpMethod.POST,
            "/auth/login",
            "/api/clientes/crear")

            .permitAll()

        // CATALOGOS PUBLICOS DE SOLO CONSULTA

        // Permitir la consulta de localidades y barrios
        // sin requerir autenticación previa.
        // Estos catálogos son utilizados en los formularios
        // de registro de clientes y trabajadores

        .requestMatchers(
            HttpMethod.GET,
            "/api/localidades",
            "/api/localidades/**",
            "/api/barrios",
            "/api/barrios/**")

            .permitAll ()

        //GESTION DE CLIENTES

        .resquestMatchers(
            HttpMethod.GET,
            "/api/clientes",
            "/api/clientes/**")

        .hasAnyAuthority(
            "ROLE_ADMIN",
            "ROLE_TRABAJADOR",
            "ROLE_CLIENTE")

            //Buscar clientes mediante POST
        .requestMatchers(
            HttpMethod.POST,
            "/api/clientes/buscar")
        .hasAnyAuthority(
            "ROLE_ADMIN",
            "ROLE_TRABAJADOR",
            "ROLE_CLIENTE")

            //Actualizar clientes
            .requestMatchers(
                HttpMethod.PUT,
                "/api/clientes/**")

                .hasAnyAuthority(
                    "ROLE_ADMIN",
                    "ROLE_TRABAJADOR")

            //Eliminar clientes

        .requestMatchers(
            HttpMethod.DELETE,
            "/api/clientes/**")

        .hasAuthority("ROLE_ADMIN")

            // GESTION DE TRABAJADORES

        .requestMatchers(
            "/api/trabajadores",
            "/api/trabajadores/**")
        .hasAuthority("ROLE_ADMIN")

            // GESTION DE USUARIOS

        .requestMatchers(
            "/api/usuarios",
            "/api/usuarios/**")

        .hasAuthority("ROLE_ADMIN")

            //DEMAS SOLICITUDES

        .anyRequest()
        .denyAll()

          // Registrar nuestro filtro JWT
        .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);

        return http.build();
 }


        //2. PROVEEDOR DE AuthenticationConfiguration

        @Bean
        public DaoAuthenticationProvider authenticationProvider(){

               // Establecer el servicio encargado de consultar usuarios
                DaoAuthenticationProvider provider = new DaoAuthenticationProvider(detallesUsuarioService);

                // Establecer el mecanismo de verificación de contraseñas
                provider.setPasswordEncoder(passwordEncoder);

                return provider;
        }

    //3. ADMINISTRADOR DE AUTENTICACION

    @Bean
    public AuthenticationManager authenticationManager(){

        return new ProviderManager(authenticationProvider());
    }

    //4.CONFIGURACION DE CORS

    @Bean

    public CorsConfigurationSource corsConfigurationSource(){

        CorsConfiguration configuration = new CorsConfiguration();

        //Origenes autorizados para consumir nuestra API
                configuration.setAllowedOrigins(List.of(
                                // el frontend de react se ejecuta en el puerto 5173 y el backend en el puerto
                                // 6031
                                "http://localhost:5173",
                                "http://localhost:6031"));

        // Métodos HTTP permitidos
                configuration.setAllowedMethods(List.of(
                                "GET",
                                "POST",
                                "PUT",
                                "PATCH",
                                "DELETE",
                                "OPTIONS"));

         // Encabezados permitidos en las solicitudes
                configuration.setAllowedHeaders(List.of(
                                "Authorization",
                                "Content-Type",
                                "Accept"));

        // Encabezados disponibles para el frontend
                configuration.setExposedHeaders(List.of(
                                "WWW-Authenticate"));

        // No utilizaremos cookies para la autenticación
                configuration.setAllowCredentials(false);

        // Tiempo de almacenamiento de la respuesta preflight
                configuration.setMaxAge(3600L);

          // Aplicar la configuración a todas las rutas
                UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

                source.registerCorsConfiguration(
                                "/**",
                                configuration);

        return source;

    }

    // 5. EVITAR EL REGISTRO DUPLICADO DEL FILTRO JWT

        @Bean
        public FilterRegistrationBean<JwtFilter> jwtFilterRegistration() {

                FilterRegistrationBean<JwtFilter> registration = new FilterRegistrationBean<>(jwtFilter);

                // Evitar que el contenedor Servlet registre
                // automáticamente nuestro filtro
                registration.setEnabled(false);

                return registration;

    }

    }


