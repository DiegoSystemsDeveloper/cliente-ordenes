package com.udem.patrones.springboot.cliente_ordenes.handler;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;
import com.udem.patrones.springboot.cliente_ordenes.service.Cache;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CacheHandler extends BaseHandler{
    private final Cache cache;

    @Override
    protected Response doHandle(RequestContext ctx) {
        String key = ctx.cacheKey();
        if (cache.has(key)) return Response.ok(cache.get(key));
        return null;
    }
}
