package com.udem.patrones.springboot.cliente_ordenes.models;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RequestContext {
    public String ip;
    public Map<String,String> headers = new HashMap<>();
    public Map<String,Object> body = new HashMap<>();
    public User principal;

    public String cacheKey() {
        return "order:" + Objects.toString(body.get("item")) + ":" + Objects.toString(body.get("qty"));
    }
}
