package com.raksmey.dev.tracking_opentelemetry.config;


import dev.raksmey.util.RandomUserUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public RandomUserUtil randomUserUtil() {
        return new RandomUserUtil();
    }

}