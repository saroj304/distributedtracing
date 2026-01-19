package com.practice.distrubtedtracingapp1.controller;

import com.practice.distrubtedtracingapp1.clent.DistributedTracingClient;
import io.micrometer.observation.annotation.Observed;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Slf4j
public class TracingApp1Controller {
    private DistributedTracingClient distributedTracingClient;

    public TracingApp1Controller(DistributedTracingClient distributedTracingClient) {
        this.distributedTracingClient = distributedTracingClient;
    }

    @PostMapping("/v1")
    @Observed(name = "trace-endpoint")
    public ResponseEntity<String> getResponse() {
        // MDC is automatically populated by Spring Boot Micrometer tracing
        log.info("Received request in /trace endpoint");

        String traceId = MDC.get("traceId");  // optional
        String spanId = MDC.get("spanId");

        String response = distributedTracingClient.makeHttpPost();
        log.info("trace id: " + traceId + " spanId: " + spanId);
        log.info("response: " + response);
        return ResponseEntity.ok(response);

    }
}
