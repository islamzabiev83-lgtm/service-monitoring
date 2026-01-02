package com.monitoring.controller;

import com.monitoring.service.MonitoringService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {
    private final MonitoringService monitoringService;
    
    public StatsController(MonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @GetMapping("/availability/{appId}")
    public ResponseEntity<Map<String, Object>> getAvailability(
            @PathVariable Long appId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        Map<String, Object> stats = monitoringService.getAvailabilityStats(appId, start, end);
        return ResponseEntity.ok(stats);
    }
}