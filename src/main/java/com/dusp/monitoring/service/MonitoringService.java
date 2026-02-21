package com.dusp.monitoring.service;

import com.dusp.monitoring.engine.*;
import com.dusp.monitoring.model.*;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MonitoringService {

    public EvaluationResponse evaluate(List<OutageEvent> events) {

        ReconciliationEngine engine = new ReconciliationEngine();
        ReconciliationEngine.Result result = engine.reconcile(events);

        if (result.getConfidence() == ConfidenceLevel.DISPUTED) {
            return new EvaluationResponse(null, false, ConfidenceLevel.DISPUTED);
        }

        OutageEvent canonical = result.getCanonical();
        boolean violation = SlaEvaluator.isViolation(canonical);

        return new EvaluationResponse(
                canonical.getSource(),
                violation,
                result.getConfidence()
        );
    }
}