package com.udem.patrones.springboot.cliente_ordenes.service;

public interface RateLimiter {
    boolean allow(String key);
}
