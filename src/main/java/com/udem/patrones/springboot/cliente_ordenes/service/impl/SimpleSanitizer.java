package com.udem.patrones.springboot.cliente_ordenes.service.impl;

import com.udem.patrones.springboot.cliente_ordenes.service.Sanitizer;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
public class SimpleSanitizer implements Sanitizer {
    @Override
    public Map<String, Object> sanitize(Map<String, Object> in) {
        Map<String,Object> out = new HashMap<>(in);
        out.computeIfPresent("item", (k,v) -> Objects.toString(v).trim());
        out.computeIfPresent("qty", (k,v) ->
                Integer.valueOf(Objects.toString(v).replaceAll("[^0-9]", "")));
        return out;
    }
}
