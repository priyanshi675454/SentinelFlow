package com.sentinelflow.core;

import java.time.Instant;

public record TrafficEvent(
    String sourceService,
    String targetService,
    String method,
    String endpoint,
    String payload,
    Instant timestamp
) {
}