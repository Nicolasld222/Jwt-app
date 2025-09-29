package com.proyectojwt.demo.dto;

public record ResetPasswordRequest(String username, String newPassword, String resetToken) { }