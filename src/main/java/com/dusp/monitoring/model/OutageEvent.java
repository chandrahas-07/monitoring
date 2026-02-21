package com.dusp.monitoring.model;

import java.time.LocalDateTime;

public class OutageEvent {

    private String feederId;
    private LocalDateTime outageStart;
    private LocalDateTime restorationTime;
    private SourceType source;

    public OutageEvent() {}

    public String getFeederId() { return feederId; }
    public void setFeederId(String feederId) { this.feederId = feederId; }

    public LocalDateTime getOutageStart() { return outageStart; }
    public void setOutageStart(LocalDateTime outageStart) { this.outageStart = outageStart; }

    public LocalDateTime getRestorationTime() { return restorationTime; }
    public void setRestorationTime(LocalDateTime restorationTime) { this.restorationTime = restorationTime; }

    public SourceType getSource() { return source; }
    public void setSource(SourceType source) { this.source = source; }
}