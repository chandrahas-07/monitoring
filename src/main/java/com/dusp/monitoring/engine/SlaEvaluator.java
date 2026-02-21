package com.dusp.monitoring.engine;

import com.dusp.monitoring.model.OutageEvent;

import java.time.Duration;

public class SlaEvaluator {

    private static final long SLA_LIMIT_MINUTES = 120;

    public static boolean isViolation(OutageEvent event) {

        long duration = Duration.between(
                event.getOutageStart(),
                event.getRestorationTime()
        ).toMinutes();

        return duration > SLA_LIMIT_MINUTES;
    }
}