package com.dusp.monitoring.model;

public class EvaluationResponse {

    private SourceType canonicalSource;
    private boolean slaViolation;
    private ConfidenceLevel confidence;

    public EvaluationResponse(SourceType canonicalSource,
                              boolean slaViolation,
                              ConfidenceLevel confidence) {
        this.canonicalSource = canonicalSource;
        this.slaViolation = slaViolation;
        this.confidence = confidence;
    }

    public SourceType getCanonicalSource() { return canonicalSource; }
    public boolean isSlaViolation() { return slaViolation; }
    public ConfidenceLevel getConfidence() { return confidence; }
}