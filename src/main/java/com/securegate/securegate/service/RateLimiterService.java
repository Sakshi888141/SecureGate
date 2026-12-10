package com.securegate.securegate.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {

    private static final int MAX_REQUESTS = 5;
    private static final long TIME_WINDOW = 60000;

    private final ConcurrentHashMap<String, RequestInfo>
            requestMap = new ConcurrentHashMap<>();

    public boolean isAllowed(String ipAddress) {

        long currentTime = System.currentTimeMillis();

        RequestInfo info = requestMap.compute(
            ipAddress, (ip, existing) -> {

                if (existing == null ||
                    currentTime - existing.startTime()
                    >= TIME_WINDOW) {

                    return new RequestInfo(1, currentTime);
                }

                return new RequestInfo(
                    Math.min(existing.count() + 1,
                             MAX_REQUESTS + 1),
                    existing.startTime()
                );
            }
        );

        return info.count() <= MAX_REQUESTS;
    }

    private record RequestInfo(
        int count, long startTime
    ) {}
}
