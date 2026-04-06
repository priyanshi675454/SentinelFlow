package com.sentinelflow.core;

public interface SecurityRule {
    boolean check(TrafficEvent event);
    String getName();
}