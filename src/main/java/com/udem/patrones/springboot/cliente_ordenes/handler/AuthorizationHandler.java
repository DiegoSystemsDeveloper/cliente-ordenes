package com.udem.patrones.springboot.cliente_ordenes.handler;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;
import com.udem.patrones.springboot.cliente_ordenes.service.AuthorizationPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthorizationHandler extends BaseHandler{
    private final AuthorizationPolicy policy;

    @Override
    protected Response doHandle(RequestContext ctx) {
        if (!policy.isAllowed(ctx.principal, ctx)) {
            return Response.error(403, "Forbidden");
        }
        return null;

    }
}
