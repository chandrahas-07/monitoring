package com.dusp.monitoring.model;

public enum SourceType {
    SCADA(1),
    OMS(2),
    MANUAL(3);

    private final int priority;

    SourceType(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}