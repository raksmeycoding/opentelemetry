package com.raksmey.dev.tracking_opentelemetry;

import dev.raksmey.autologging.annotation.EnableAutoLogging;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableAutoLogging
@SpringBootApplication
public class TrackingOpentelemetryApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrackingOpentelemetryApplication.class, args);
	}

}
