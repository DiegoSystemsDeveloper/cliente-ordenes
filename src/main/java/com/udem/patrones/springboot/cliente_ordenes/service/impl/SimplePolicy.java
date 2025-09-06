package com.udem.patrones.springboot.cliente_ordenes.service.impl;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Role;
import com.udem.patrones.springboot.cliente_ordenes.models.User;
import com.udem.patrones.springboot.cliente_ordenes.service.AuthorizationPolicy;
import org.springframework.stereotype.Service;

@Service
public class SimplePolicy implements AuthorizationPolicy {
    @Override
    public boolean isAllowed(User user, RequestContext ctx) {
        return user != null && (user.hasRole(Role.ADMIN) || "create".equals(ctx.body.get("action")));
    }
}
