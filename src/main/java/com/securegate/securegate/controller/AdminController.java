package com.securegate.securegate.controller;

import com.securegate.securegate.model.RequestLog;
import com.securegate.securegate.service.RequestLogService;
import com.securegate.securegate.service.IpBlockService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final RequestLogService requestLogService;
    private final IpBlockService ipBlockService;

    public AdminController(
            RequestLogService requestLogService,
            IpBlockService ipBlockService) {

        this.requestLogService = requestLogService;
        this.ipBlockService = ipBlockService;
    }

    @GetMapping("/dashboard")
    public Map<String, String> dashboard() {

        return Map.of(
                "message", "Welcome to SecureGate Admin Dashboard",
                "role", "ADMIN",
                "status", "success"
        );
    }

    @GetMapping("/stats")
    public Map<String, Object> getStatistics() {
        return requestLogService.getStatistics();
    }

    @GetMapping("/logs")
    public List<RequestLog> getLogs() {
        return requestLogService.getRecentLogs();
    }

    @PostMapping("/block")
    public ResponseEntity<?> blockIp(
            @RequestBody BlockRequest request) {

        if (request.ipAddress() == null
                || request.ipAddress().isBlank()) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", "IP address is required"));
        }

        try {
            ipBlockService.blockIp(
                    request.ipAddress().trim(),
                    request.minutes());

            return ResponseEntity.ok(Map.of(
                    "message", "IP address blocked successfully",
                    "ipAddress", request.ipAddress().trim(),
                    "durationMinutes", request.minutes()
            ));

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/unblock")
    public ResponseEntity<?> unblockIp(
            @RequestBody UnblockRequest request) {

        if (request.ipAddress() == null
                || request.ipAddress().isBlank()) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", "IP address is required"));
        }

        ipBlockService.unblockIp(
                request.ipAddress().trim());

        return ResponseEntity.ok(Map.of(
                "message", "IP restriction removed",
                "ipAddress", request.ipAddress().trim()
        ));
    }

    @GetMapping("/blocked-ips")
    public Map<String, Long> getBlockedIps() {
        return ipBlockService.getBlockedIps();
    }

    public record BlockRequest(
            String ipAddress,
            int minutes) {
    }

    public record UnblockRequest(
            String ipAddress) {
    }
}

