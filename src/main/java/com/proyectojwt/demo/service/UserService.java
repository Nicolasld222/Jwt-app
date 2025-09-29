package com.proyectojwt.demo.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    private final Map<String, String> users = new HashMap<>();
    private final Map<String, String> resetTokens = new HashMap<>();

    public boolean register(String username, String password) {
        if (users.containsKey(username)) return false;
        users.put(username, password);
        return true;
    }

    public boolean validateUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public String generateResetToken(String username) {
        String token = "reset-" + System.currentTimeMillis();
        resetTokens.put(username, token);
        return token;
    }

    public boolean resetPassword(String username, String newPassword, String token) {
        if (resetTokens.containsKey(username) && resetTokens.get(username).equals(token)) {
            users.put(username, newPassword);
            resetTokens.remove(username);
            return true;
        }
        return false;
    }
}