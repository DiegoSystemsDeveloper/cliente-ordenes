package com.udem.patrones.springboot.cliente_ordenes.config;

import com.udem.patrones.springboot.cliente_ordenes.handler.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PipelineConfig {
    @Bean
    public Handler pipeline(AuthHandler h1,
                            SanitizeHandler h2,
                            RateLimitHandler h3,
                            CacheHandler h4,
                            AuthorizationHandler h5,
                            OrderHandler h6) {
        h1.setNext(h2).setNext(h3).setNext(h4).setNext(h5).setNext(h6);
        return h1;
    }
}
