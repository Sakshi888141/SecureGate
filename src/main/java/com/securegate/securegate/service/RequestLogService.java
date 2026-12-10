package com.securegate.securegate.service;

import com.securegate.securegate.model.RequestLog;
import com.securegate.securegate.repository.RequestLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RequestLogService {

    private final RequestLogRepository requestLogRepository;

    public RequestLogService(
            RequestLogRepository requestLogRepository) {
        this.requestLogRepository = requestLogRepository;
    }

    public void logRequest(
            String ipAddress,
            String endpoint,
            String httpMethod,
            int statusCode,
            String requestStatus) {

        RequestLog requestLog = new RequestLog(
                ipAddress,
                endpoint,
                httpMethod,
                statusCode,
                requestStatus
        );

        requestLogRepository.save(requestLog);
    }

    public List<RequestLog> getRecentLogs() {
        return requestLogRepository
                .findTop50ByOrderByTimestampDesc();
    }

    public Map<String, Object> getStatistics() {

        long total = requestLogRepository.count();

        long allowed = requestLogRepository
                .countByRequestStatus("ALLOWED");

        long blocked = requestLogRepository
                .countByRequestStatus("BLOCKED");

        double allowedPercentage = total == 0
                ? 0 : (allowed * 100.0) / total;

        double blockedPercentage = total == 0
                ? 0 : (blocked * 100.0) / total;

        return Map.of(
                "totalRequests", total,
                "allowedRequests", allowed,
                "blockedRequests", blocked,
                "allowedPercentage", allowedPercentage,
                "blockedPercentage", blockedPercentage
        );
    }
}
