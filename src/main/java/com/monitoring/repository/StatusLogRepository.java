package com.monitoring.repository;

import com.monitoring.entity.StatusLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface StatusLogRepository extends JpaRepository<StatusLog, Long> {
    List<StatusLog> findByAppIdAndTimestampBetween(Long appId, LocalDateTime start, LocalDateTime end);
}