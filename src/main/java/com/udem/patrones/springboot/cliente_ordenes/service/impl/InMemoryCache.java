package com.udem.patrones.springboot.cliente_ordenes.service.impl;

import com.udem.patrones.springboot.cliente_ordenes.service.Cache;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InMemoryCache implements Cache {
    private final Map<String,Object> map = new ConcurrentHashMap<>();

    @Override
    public boolean has(String k){ return map.containsKey(k); }
    @Override
    public Object get(String k){ return map.get(k); }
    @Override
    public void put(String k, Object v){ map.put(k, v); }

}
