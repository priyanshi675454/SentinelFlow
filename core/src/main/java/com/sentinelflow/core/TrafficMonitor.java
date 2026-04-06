package com.sentinelflow.core;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TrafficMonitor {
    private final List<TrafficObserver> observers = new CopyOnWriteArrayList<>();

    public void addObserver(TrafficObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(TrafficObserver observer) {
        observers.remove(observer);
    }

    public void notifyEvent(TrafficEvent event) {
        for (TrafficObserver observer : observers) {
            observer.onTrafficEvent(event);
        }
    }
}