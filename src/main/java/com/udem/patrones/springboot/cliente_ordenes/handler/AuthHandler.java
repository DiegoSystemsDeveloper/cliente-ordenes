package com.udem.patrones.springboot.cliente_ordenes.handler;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;
import com.udem.patrones.springboot.cliente_ordenes.models.User;
import com.udem.patrones.springboot.cliente_ordenes.service.AuthService;
import org.springframework.stereotype.Component;

@Component
public class AuthHandler extends BaseHandler{
    private final AuthService auth;
    public AuthHandler(AuthService auth){ this.auth = auth; }

    @Override
    protected Response doHandle(RequestContext ctx) {
        User user = auth.authenticate(ctx.headers);
        if (user == null) return Response.error(401, "Unauthorized");
        ctx.principal = user;
        return null;
    }
}
