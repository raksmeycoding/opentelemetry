package com.raksmey.dev.tracking_opentelemetry.config;


import dev.raksmey.funtion.AsyncConfigCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AsyncConfig  {

    @Bean
    public AsyncConfigCustomizer asyncConfigCustomizer() {
        return AsyncConfigCustomizer
                .withDefaults()
                .andThen(executor -> {
                    executor.setQueueCapacity(100);
                    executor.setMaxPoolSize(32);
                    executor.setCorePoolSize(16);
                    executor.setThreadNamePrefix("Async-");
                });
    }
}
