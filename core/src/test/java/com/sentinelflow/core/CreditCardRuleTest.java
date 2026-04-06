package com.sentinelflow.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;

class CreditCardRuleTest {

    private final CreditCardRule rule = new CreditCardRule();

    @Test
    void shouldDetectCreditCardNumber() {
        TrafficEvent event = new TrafficEvent(
            "service1",
            "service2",
            "POST",
            "/api/payment",
            "{\"card\":\"4111111111111111\"}",
            Instant.now()
        );

        assertTrue(rule.check(event), "Should detect credit card number");
    }

    @Test
    void shouldNotDetectValidPayloadWithoutCard() {
        TrafficEvent event = new TrafficEvent(
            "service1",
            "service2",
            "GET",
            "/api/user",
            "{\"name\":\"John Doe\"}",
            Instant.now()
        );

        assertFalse(rule.check(event), "Should not detect when no card present");
    }

    @Test
    void shouldReturnCorrectName() {
        assertEquals("Credit Card Detection", rule.getName());
    }
}