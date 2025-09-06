package com.udem.patrones.springboot.cliente_ordenes.service.impl;

import com.udem.patrones.springboot.cliente_ordenes.models.Role;
import com.udem.patrones.springboot.cliente_ordenes.models.User;
import com.udem.patrones.springboot.cliente_ordenes.service.AuthService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class SimpleAuthService implements AuthService {
    @Override
    public User authenticate(Map<String,String> creds) {
        String token = creds.getOrDefault("authorization", "");
        if (token.equals("Bearer admin")) return new User("1", Set.of(Role.ADMIN));
        if (token.equals("Bearer user")) return new User("2", Set.of(Role.USER));
        return null;
    }
}
