package org.example.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.OffsetDateTime;

@SpringBootApplication
public class Application {
    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    ApplicationRunner startupLogger(
            @Value("${app.version:1.0.0-SNAPSHOT}") String version,
            @Value("${spring.profiles.active:default}") String environment
    ) {
        return args -> logger.info(
                "event=application_startup status=started timestamp={} version={} environment={}",
                OffsetDateTime.now(),
                version,
                environment
        );
    }
}