package com.sentinelflow.core;

import java.util.regex.Pattern;

public class CreditCardRule implements SecurityRule {
    private static final Pattern CREDIT_CARD_PATTERN = Pattern.compile("\\b\\d{4}[ -]?\\d{4}[ -]?\\d{4}[ -]?\\d{4}\\b");

    @Override
    public boolean check(TrafficEvent event) {
        return CREDIT_CARD_PATTERN.matcher(event.payload()).find();
    }

    @Override
    public String getName() {
        return "Credit Card Detection";
    }
}