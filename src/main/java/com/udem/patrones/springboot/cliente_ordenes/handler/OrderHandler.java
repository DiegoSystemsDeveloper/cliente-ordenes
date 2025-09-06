package com.udem.patrones.springboot.cliente_ordenes.handler;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;
import com.udem.patrones.springboot.cliente_ordenes.service.Cache;
import com.udem.patrones.springboot.cliente_ordenes.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderHandler extends BaseHandler{
    private final OrderService service;
    private final Cache cache;

    @Override
    protected Response doHandle(RequestContext ctx) {
        Object result = service.createOrder(ctx);
        cache.put(ctx.cacheKey(), result);
        return Response.ok(result);
    }
}
