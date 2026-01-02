package com.monitoring.repository;

import com.monitoring.entity.AppConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppConfigRepository extends JpaRepository<AppConfig, Long> {
    List<AppConfig> findByActiveTrue();
}