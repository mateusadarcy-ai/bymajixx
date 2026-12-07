package com.sena.bymajixx.services;

public interface IntentosLoginServices {

    // Registrar un intento de autenticación fallido
    void registrarIntentoFallido(String username);

    // Reiniciar los intentos después de una autenticación exitosa
    void reiniciarIntentos(String username);
}
