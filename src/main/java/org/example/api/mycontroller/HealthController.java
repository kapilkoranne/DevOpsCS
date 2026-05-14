package org.example.api.mycontroller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
public class HealthController {
    private static final Logger logger = LoggerFactory.getLogger(HealthController.class);

    @Value("${app.version:1.0.0-SNAPSHOT}")
    private String version;

    @Value("${spring.profiles.active:default}")
    private String environment;

    @GetMapping("/health")
    public ResponseEntity<HealthResponse> getHealth() {
        logger.info("event=api_request method=GET path=/health status=processing");

        HealthResponse response = new HealthResponse(
                "UP",
                OffsetDateTime.now(),
                version,
                environment
        );

        logger.info("event=api_response method=GET path=/health status=200");

        return ResponseEntity.ok(response);
    }
}
