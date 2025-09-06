package com.udem.patrones.springboot.cliente_ordenes.models;

public record Response(int status, Object payload) {
    public static Response ok(Object payload) {
        return new Response(200, payload);
    }

    public static Response error(int status, String msg) {
        return new Response(status, msg);
    }
}
