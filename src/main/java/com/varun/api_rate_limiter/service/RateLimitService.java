package com.varun.api_rate_limiter.service;

import com.varun.api_rate_limiter.model.ApiLog;
import com.varun.api_rate_limiter.repository.ApiLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RateLimitService {

    private static final int MAX_REQUESTS = 5;

    @Autowired
    private ApiLogRepository apiLogRepository;

    public boolean allowRequest(String apiKey, String endpoint) {

        LocalDateTime oneMinuteAgo = LocalDateTime.now().minusMinutes(1);

        long requestCount = apiLogRepository.countByApiKeyAndRequestTimeAfter(apiKey, oneMinuteAgo);

        if (requestCount >= MAX_REQUESTS) {
            return false;
        }

        ApiLog log = new ApiLog();
        log.setApiKey(apiKey);
        log.setEndpoint(endpoint);
        log.setRequestTime(LocalDateTime.now());

        apiLogRepository.save(log);

        return true;
    }
}