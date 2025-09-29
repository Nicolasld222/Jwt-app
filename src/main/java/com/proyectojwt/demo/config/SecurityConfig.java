package com.proyectojwt.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // desactiva CSRF (para pruebas con Postman)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll() // público: login y register
                        .anyRequest().authenticated()           // todo lo demás requiere JWT
                );

        return http.build();
    }
}
