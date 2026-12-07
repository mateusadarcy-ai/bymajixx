package com.sena.bymajixx.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;

@Service
public class JwtService {
    private final SecretKey clave;
    private final long tiempoExpiracion;
    private final JwtParser jwtParser;

    public JwtService(
        @Value ("${security.jwt.secret}") String claveSecreta,
        @Value ("${security.jwt.expiration}") long tiempoExpiracion){
            this.clave=obtenerClave(claveSecreta);
            if(tiempoExpiracion <= 0){
                throw new IllegalArgumentException("El tiempo de expiración debe ser mayor a cero");
            }
            this.tiempoExpiracion=tiempoExpiracion;
            this.jwtParser= Jwts.parser()
            .verifyWith(this.clave)
            .build();
        }

    private SecretKey obtenerClave(String claveSecreta) {

        // Recuperar los bytes originales de la clave Base64
        byte[] claveBytes = Decoders.BASE64.decode(claveSecreta);

        // Construir la clave criptográfica
        return Keys.hmacShaKeyFor(claveBytes);
    }

    // GENERAR TOKEN JWT

    public String generarToken(String usuario) {

        // Validar el identificador del usuario
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("El usuario es obligatorio para generar el token");
        }
        Date fechaEmision = new Date();

        // Calcular la fecha de expiración
        Date fechaExpiracion = new Date(
                fechaEmision.getTime() + tiempoExpiracion);

        // Construir y firmar el JWT
        return Jwts.builder()
                .subject(usuario)
                .issuedAt(fechaEmision)
                .expiration(fechaExpiracion)
                .signWith(clave, Jwts.SIG.HS256)
                .compact();
    }

    private Claims obtenerClaims(String token) {
        return jwtParser.parseSignedClaims(token).getPayload();

    }

    public String extraerUsuario(String token) {
        return obtenerClaims(token).getSubject();
    }

    public Date extraerEmision(String token) {
        return obtenerClaims(token).getIssuedAt();
    }

    public Date extraerExpiracion(String token) {
        return obtenerClaims(token).getExpiration();
    }
    private boolean tokenExpirado(Claims claims) {

        Date expiracion = claims.getExpiration();

        // Rechazar tokens sin fecha de expiración
        // o cuya fecha de vencimiento ya se cumplió
        return expiracion == null
                || !expiracion.after(new Date());
    }

    public boolean validarToken(String token,UserDetails userDetails) {
        try {
            Claims claims = obtenerClaims(token);
            String usuario = claims.getSubject();
            return usuario!=null && usuario.equals(userDetails.getUsername()) && !tokenExpirado(claims);

        } catch(JwtException | IllegalArgumentException ex) {
            return false;
        }
    }
    

}
