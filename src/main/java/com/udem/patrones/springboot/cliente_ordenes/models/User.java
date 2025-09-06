package com.udem.patrones.springboot.cliente_ordenes.models;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.Set;

@RequiredArgsConstructor
public class User {
    private final String id;
    private final Set<Role> roles;

    public boolean hasRole(Role role){
        return roles!=null && roles.contains(role);
    }
    public String id(){
        return id;
    }
}
