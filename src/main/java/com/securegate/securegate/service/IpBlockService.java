package com.securegate.securegate.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class IpBlockService {

    private final Map<String, Long> blockedIps =
            new ConcurrentHashMap<>();

    public void blockIp(String ipAddress, int minutes) {

        if (minutes < 1 || minutes > 1440) {
            throw new IllegalArgumentException(
                    "Duration must be between 1 and 1440 minutes");
        }

        long expiryTime = System.currentTimeMillis()
                + (minutes * 60_000L);

        blockedIps.put(ipAddress, expiryTime);
    }

    public void unblockIp(String ipAddress) {
        blockedIps.remove(ipAddress);
    }

    public boolean isBlocked(String ipAddress) {

        Long expiryTime = blockedIps.get(ipAddress);

        if (expiryTime == null) {
            return false;
        }

        if (System.currentTimeMillis() >= expiryTime) {
            blockedIps.remove(ipAddress, expiryTime);
            return false;
        }

        return true;
    }

    public Map<String, Long> getBlockedIps() {

        long now = System.currentTimeMillis();

        blockedIps.entrySet().removeIf(
                entry -> entry.getValue() <= now);

        return Map.copyOf(blockedIps);
    }
}
