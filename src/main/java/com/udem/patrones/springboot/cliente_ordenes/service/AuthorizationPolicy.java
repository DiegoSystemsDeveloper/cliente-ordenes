package com.udem.patrones.springboot.cliente_ordenes.service;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.User;

public interface AuthorizationPolicy {
    boolean isAllowed(User user, RequestContext ctx);
}
