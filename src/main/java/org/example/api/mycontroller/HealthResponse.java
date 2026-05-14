package org.example.api.mycontroller;

import java.time.OffsetDateTime;

public record HealthResponse(
        String status,
        OffsetDateTime timestamp,
        String version,
        String environment
) {
}
