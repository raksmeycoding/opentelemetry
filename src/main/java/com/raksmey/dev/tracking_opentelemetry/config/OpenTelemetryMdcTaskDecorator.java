package com.raksmey.dev.tracking_opentelemetry.config;

import io.opentelemetry.context.Context;
import io.opentelemetry.context.Scope;
import org.slf4j.MDC;
import org.springframework.core.task.TaskDecorator;

import java.util.Map;

public class OpenTelemetryMdcTaskDecorator implements TaskDecorator {


    @Override
    public Runnable decorate(Runnable runnable) {
        // Capture current MDC
        Map<String, String> mdcContext = MDC.getCopyOfContextMap();
        // Capture current OpenTelemetry context
        Context otelContext = Context.current();

        return () -> {
            try {
                // Restore MDC
                if (mdcContext != null) {
                    MDC.setContextMap(mdcContext);
                }

                // Restore OpenTelemetry context
                try (Scope scope = otelContext.makeCurrent()) {
                    runnable.run();
                }

            } finally {
                MDC.clear();
                // OpenTelemetry context is automatically reverted when Scope is closed
            }
        };
    }
}