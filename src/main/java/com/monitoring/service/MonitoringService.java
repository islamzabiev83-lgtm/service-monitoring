package com.monitoring.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.monitoring.entity.AppConfig;
import com.monitoring.entity.StatusLog;
import com.monitoring.repository.AppConfigRepository;
import com.monitoring.repository.StatusLogRepository;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class MonitoringService {
    private final AppConfigRepository appConfigRepository;
    private final StatusLogRepository statusLogRepository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    public MonitoringService(AppConfigRepository appConfigRepository, 
                           StatusLogRepository statusLogRepository) {
        this.appConfigRepository = appConfigRepository;
        this.statusLogRepository = statusLogRepository;
    }
    
    public void checkAppStatus(AppConfig app) {
        String status = "DOWN";
        String details = "";
        
        try {
            long startTime = System.currentTimeMillis();
            
            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
            
            ResponseEntity<String> response = restTemplate.exchange(
                app.getUrl(),
                HttpMethod.GET,
                new HttpEntity<>(headers),
                String.class
            );
            
            long responseTime = System.currentTimeMillis() - startTime;
            
            if (response.getStatusCode() == HttpStatus.OK) {
                JsonNode root = objectMapper.readTree(response.getBody());
                JsonNode statusNode = root.path("status");
                if (!statusNode.isMissingNode()) {
                    status = statusNode.asText().toUpperCase();
                    details = "Response time: " + responseTime + "ms";
                }
            }
        } catch (Exception e) {
            details = e.getMessage();
        }
        
        StatusLog log = new StatusLog();
        log.setApp(app);
        log.setStatus(status);
        log.setTimestamp(LocalDateTime.now());
        log.setDetails(details);
        
        statusLogRepository.save(log);
    }
    
    public Map<String, Object> getAvailabilityStats(Long appId, LocalDateTime start, LocalDateTime end) {
        List<StatusLog> logs = statusLogRepository.findByAppIdAndTimestampBetween(appId, start, end);
        
        long total = logs.size();
        long upCount = logs.stream().filter(l -> "UP".equals(l.getStatus())).count();
        double availability = total > 0 ? (upCount * 100.0 / total) : 0.0;
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("appId", appId);
        stats.put("start", start);
        stats.put("end", end);
        stats.put("availabilityPercentage", Math.round(availability * 100.0) / 100.0);
        stats.put("totalChecks", total);
        stats.put("upChecks", upCount);
        stats.put("downChecks", total - upCount);
        
        return stats;
    }
    
    public List<AppConfig> getAllApps() {
        return appConfigRepository.findAll();
    }
}