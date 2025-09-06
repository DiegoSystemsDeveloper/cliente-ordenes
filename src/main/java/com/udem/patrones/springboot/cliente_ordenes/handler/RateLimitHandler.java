package com.udem.patrones.springboot.cliente_ordenes.handler;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;
import com.udem.patrones.springboot.cliente_ordenes.service.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RateLimitHandler extends BaseHandler{
    private final RateLimiter limiter;

    @Override
    protected Response doHandle(RequestContext ctx) {
        String key = "ip:" + ctx.ip;
        if (!limiter.allow(key)) return Response.error(429, "Too Many Requests");
        return null;
    }
}
