package com.dusp.monitoring.engine;

import java.time.Duration;
import java.util.Comparator;
import java.util.List;

import com.dusp.monitoring.model.ConfidenceLevel;
import com.dusp.monitoring.model.OutageEvent;

public class ReconciliationEngine {

    private static final long TOLERANCE_MINUTES = 30;

    public Result reconcile(List<OutageEvent> events) {

        events.sort(Comparator.comparingInt(e -> e.getSource().getPriority()));

        OutageEvent primary = events.get(0);

        for (OutageEvent event : events) {
            long diff = Math.abs(
                    Duration.between(primary.getOutageStart(),
                            event.getOutageStart()).toMinutes()
            );

            if (diff > TOLERANCE_MINUTES) {
                return new Result(null, ConfidenceLevel.DISPUTED);
            }
        }

        return new Result(primary, ConfidenceLevel.HIGH);
    }

    public static class Result {
        private OutageEvent canonical;
        private ConfidenceLevel confidence;

        public Result(OutageEvent canonical, ConfidenceLevel confidence) {
            this.canonical = canonical;
            this.confidence = confidence;
        }

        public OutageEvent getCanonical() { return canonical; }
        public ConfidenceLevel getConfidence() { return confidence; }
    }
}