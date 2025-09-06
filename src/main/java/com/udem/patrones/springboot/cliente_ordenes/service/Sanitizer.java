package com.udem.patrones.springboot.cliente_ordenes.service;

import java.util.Map;

public interface Sanitizer {
    Map<String,Object> sanitize(Map<String,Object> in);
}
