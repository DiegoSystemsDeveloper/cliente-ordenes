package com.udem.patrones.springboot.cliente_ordenes.controller;

import com.udem.patrones.springboot.cliente_ordenes.handler.Handler;
import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final Handler pipeline;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Map<String,Object> body,
                                         HttpServletRequest servletReq,
                                         @RequestHeader Map<String,String> headers) {
        RequestContext ctx = new RequestContext();
        ctx.ip = servletReq.getRemoteAddr();
        ctx.headers = headers;
        ctx.body = new HashMap<>(body);

        Response resp = pipeline.handle(ctx);
        return ResponseEntity.status(resp.status()).body(resp.payload());
    }
}
