package com.proyectojwt.demo.controller;

import com.proyectojwt.demo.dto.*;
import com.proyectojwt.demo.service.UserService;
import com.proyectojwt.demo.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // 1. Registro
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (userService.register(request.username(), request.password())) {
            return ResponseEntity.ok("Usuario registrado con éxito");
        }
        return ResponseEntity.badRequest().body("Usuario ya existe");
    }

    // 2. Login (genera tokens)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (userService.validateUser(request.username(), request.password())) {
            String accessToken = JwtUtil.generarToken(request.username());
            String refreshToken = JwtUtil.generarToken(request.username()); // para demo, igual que access
            return ResponseEntity.ok(new JwtResponse(accessToken, refreshToken));
        }
        return ResponseEntity.status(401).body("Credenciales inválidas");
    }

    // 3. Reset password
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordRequest request) {
        if (userService.resetPassword(request.username(), request.newPassword(), request.resetToken())) {
            return ResponseEntity.ok("Contraseña restablecida correctamente");
        }
        return ResponseEntity.badRequest().body("Token inválido o expirado");
    }

    // 4. Información del usuario autenticado
    @GetMapping("/me")
    public ResponseEntity<?> me(@RequestHeader("Authorization") String bearerToken) {
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            String token = bearerToken.substring(7);
            String username = JwtUtil.validarToken(token);
            if (username != null) {
                return ResponseEntity.ok("Usuario autenticado: " + username);
            }
        }
        return ResponseEntity.status(401).body("Token inválido o expirado");
    }
}
