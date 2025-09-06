package com.udem.patrones.springboot.cliente_ordenes.service;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;

public interface OrderService {
    Object createOrder(RequestContext ctx);
}
