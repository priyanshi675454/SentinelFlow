package com.sentinelflow.core;

import java.util.List;

public class RedFlagSystem {
    private final List<SecurityRule> rules;

    public RedFlagSystem(List<SecurityRule> rules) {
        this.rules = rules;
    }

    public boolean hasRedFlag(TrafficEvent event) {
        return rules.stream().anyMatch(rule -> rule.check(event));
    }
}