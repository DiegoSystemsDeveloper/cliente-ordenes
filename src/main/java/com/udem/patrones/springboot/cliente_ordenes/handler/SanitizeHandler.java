package com.udem.patrones.springboot.cliente_ordenes.handler;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;
import com.udem.patrones.springboot.cliente_ordenes.service.Sanitizer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SanitizeHandler extends BaseHandler{

    private final Sanitizer sanitizer;

    @Override
    protected Response doHandle(RequestContext ctx) {
        ctx.body = sanitizer.sanitize(ctx.body);
        return null;
    }
}
