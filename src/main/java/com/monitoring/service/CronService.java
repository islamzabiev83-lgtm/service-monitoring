package com.monitoring.service;

import com.monitoring.entity.AppConfig;
import com.monitoring.repository.AppConfigRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CronService {
    private static final Logger log = LoggerFactory.getLogger(CronService.class);
    
    private final MonitoringService monitoringService;
    private final AppConfigRepository appConfigRepository;
    
    public CronService(MonitoringService monitoringService, AppConfigRepository appConfigRepository) {
        this.monitoringService = monitoringService;
        this.appConfigRepository = appConfigRepository;
    }
    
    @Scheduled(cron = "${monitoring.cron}")
    public void checkAllApps() {
        List<AppConfig> activeApps = appConfigRepository.findByActiveTrue();
        
        if (activeApps.isEmpty()) {
            log.debug("No active apps to monitor");
            return;
        }
        
        log.info("Checking {} active apps", activeApps.size());
        
        activeApps.forEach(app -> {
            try {
                monitoringService.checkAppStatus(app);
                log.debug("Checked app: {} ({})", app.getName(), app.getUrl());
            } catch (Exception e) {
                log.error("Error checking app {}: {}", app.getName(), e.getMessage());
            }
        });
    }
}