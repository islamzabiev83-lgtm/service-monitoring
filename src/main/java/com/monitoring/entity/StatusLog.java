package com.monitoring.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "status_logs")
public class StatusLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "app_id")
    private AppConfig app;

    @Column(nullable = false)
    private String status;

    private LocalDateTime timestamp;

    private String details;

    // Constructors
    public StatusLog() {}

    public StatusLog(AppConfig app, String status, LocalDateTime timestamp, String details) {
        this.app = app;
        this.status = status;
        this.timestamp = timestamp;
        this.details = details;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public AppConfig getApp() {
        return app;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDetails() {
        return details;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setApp(AppConfig app) {
        this.app = app;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}