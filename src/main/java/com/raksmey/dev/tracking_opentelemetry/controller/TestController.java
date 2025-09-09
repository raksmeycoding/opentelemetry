package com.raksmey.dev.tracking_opentelemetry.controller;


import io.opentelemetry.api.trace.Span;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    private static final Logger logger = LoggerFactory.getLogger(TestController.class);

    @GetMapping("/trace")
    public String testTrace() {
        Span currentSpan = Span.current();
        String traceId = currentSpan.getSpanContext().getTraceId();
        String spanId = currentSpan.getSpanContext().getSpanId();

        logger.info("Trace ID: {}", traceId);
        logger.info("Span ID: {}", spanId);
        logger.info("This is a test log message with trace context");

        return "Trace ID: " + traceId + ", Span ID: " + spanId;
    }
}