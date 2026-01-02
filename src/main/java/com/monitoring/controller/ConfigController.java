package com.monitoring.controller;

import com.monitoring.entity.AppConfig;
import com.monitoring.repository.AppConfigRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/config")
public class ConfigController {
    
    private final AppConfigRepository appConfigRepository;
    
    public ConfigController(AppConfigRepository appConfigRepository) {
        this.appConfigRepository = appConfigRepository;
    }
    
    @GetMapping
    public ResponseEntity<List<AppConfig>> getAllConfigs() {
        return ResponseEntity.ok(appConfigRepository.findAll());
    }
    
    @PostMapping
    public ResponseEntity<AppConfig> createConfig(@RequestBody AppConfig appConfig) {
        return ResponseEntity.ok(appConfigRepository.save(appConfig));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<AppConfig> updateConfig(@PathVariable Long id, @RequestBody AppConfig appConfig) {
        appConfig.setId(id);
        return ResponseEntity.ok(appConfigRepository.save(appConfig));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConfig(@PathVariable Long id) {
        appConfigRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}