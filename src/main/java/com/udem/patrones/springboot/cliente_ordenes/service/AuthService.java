package com.udem.patrones.springboot.cliente_ordenes.service;

import com.udem.patrones.springboot.cliente_ordenes.models.User;

import java.util.Map;

public interface AuthService {
    User authenticate(Map<String,String> creds);
}
