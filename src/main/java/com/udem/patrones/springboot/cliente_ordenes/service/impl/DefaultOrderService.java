package com.udem.patrones.springboot.cliente_ordenes.service.impl;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class DefaultOrderService implements OrderService {
    @Override
    public Object createOrder(RequestContext ctx) {
        return Map.of("orderId", UUID.randomUUID().toString(),
                "item", ctx.body.get("item"),
                "qty", ctx.body.get("qty"));
    }
}
