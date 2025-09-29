package com.proyectojwt.demo.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {
    private static final String SECRET_KEY = "clave_super_secreta_para_demo_de_jwt123456";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hora

    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public static String generarToken(String username) {
        return Jwts.builder()
                .setSubject(username)                                                   // el "dueño" del token (ej: usuario)
                .setIssuer("AppJWT-Demo")                                               // quién lo emitió
                .setIssuedAt(new Date())                                                // fecha de creación
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))  // fecha de expiración
                .signWith(key, SignatureAlgorithm.HS256)                                // firma con clave secreta + algoritmo
                .compact();                                                             // genera el token como String
    }

    // Validar token
    public static String validarToken(String token) {
        try {
            Jws<Claims> claims = Jwts.parserBuilder()
                    .setSigningKey(key)     // clave usada para verificar la firma
                    .build()
                    .parseClaimsJws(token); // decodifica y valida el JWT

            return claims.getBody().getSubject(); // devuelve el username
        } catch (JwtException e) {
            return null; // si está mal firmado, expirado o corrupto
        }
    }
}
