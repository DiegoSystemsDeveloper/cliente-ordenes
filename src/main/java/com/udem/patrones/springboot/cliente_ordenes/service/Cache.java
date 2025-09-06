package com.udem.patrones.springboot.cliente_ordenes.service;

public interface Cache {
    boolean has(String key);
    Object get(String key);
    void put(String key, Object value);
}
