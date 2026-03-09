package com.varun.api_rate_limiter.repository;

import com.varun.api_rate_limiter.model.ApiLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;

public interface ApiLogRepository extends JpaRepository<ApiLog, Long> {

    long countByApiKeyAndRequestTimeAfter(String apiKey, LocalDateTime time);

}