package com.sena.bymajixx.services;

import com.sena.bymajixx.dto.auth.LoginRequestDto;
import com.sena.bymajixx.dto.auth.LoginResponseDto;

public interface AuthService {

    // Autenticar al usuario y generar el token JWT
    LoginResponseDto login(LoginRequestDto dto);
}
