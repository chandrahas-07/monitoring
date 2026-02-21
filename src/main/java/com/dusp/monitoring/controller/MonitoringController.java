package com.dusp.monitoring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dusp.monitoring.model.EvaluationResponse;
import com.dusp.monitoring.model.OutageEvent;
import com.dusp.monitoring.service.MonitoringService;

@RestController
@RequestMapping("/api/monitoring")
public class MonitoringController {

    private final MonitoringService service;

    public MonitoringController(MonitoringService service) {
        this.service = service;
    }

    @PostMapping("/evaluate")
    public EvaluationResponse evaluate(@RequestBody List<OutageEvent> events) {
        return service.evaluate(events);
    }
}