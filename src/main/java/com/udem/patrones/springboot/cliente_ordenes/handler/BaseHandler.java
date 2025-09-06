package com.udem.patrones.springboot.cliente_ordenes.handler;

import com.udem.patrones.springboot.cliente_ordenes.models.RequestContext;
import com.udem.patrones.springboot.cliente_ordenes.models.Response;

public abstract class BaseHandler implements Handler{
    private Handler next;

    @Override
    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    @Override
    public Response handle(RequestContext ctx) {
        Response response = doHandle(ctx);
        return (response == null && next != null) ? next.handle(ctx) : response;
    }

    protected abstract Response doHandle(RequestContext ctx);
}
