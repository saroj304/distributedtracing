/*
package com.practice.distrubtedtracingapp1.controller;

import io.micrometer.tracing.Tracer;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@Slf4j
public class MyBusinessService {

    @Autowired
    private Tracer tracer;

    public void myBusinessLogic() {
        var span = tracer.nextSpan().name("my-business-span").start();
        try (var scope = tracer.withSpan(span)) {
            MDC.put("traceId", span.context().traceId());
            MDC.put("spanId", span.context().spanId());

            log.info("Inside custom span");

        } finally {
            span.end();
            MDC.clear(); // very important to avoid leaking trace context
        }
    }
}
*/
