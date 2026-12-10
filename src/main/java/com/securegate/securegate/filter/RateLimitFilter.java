package com.securegate.securegate.filter;

import com.securegate.securegate.service.RateLimiterService;
import com.securegate.securegate.service.RequestLogService;
import com.securegate.securegate.service.IpBlockService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final RateLimiterService rateLimiterService;
    private final RequestLogService requestLogService;
    private final IpBlockService ipBlockService;

    public RateLimitFilter(
            RateLimiterService rateLimiterService,
            RequestLogService requestLogService,
            IpBlockService ipBlockService) {

        this.rateLimiterService = rateLimiterService;
        this.requestLogService = requestLogService;
        this.ipBlockService = ipBlockService;
    }

    @Override
    protected boolean shouldNotFilter(
            HttpServletRequest request) {

        return !request.getServletPath().startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String ipAddress = request.getRemoteAddr();
        String endpoint = request.getRequestURI();
        String httpMethod = request.getMethod();

        boolean adminEndpoint =
                request.getServletPath().startsWith("/api/admin/");

        if (!adminEndpoint && ipBlockService.isBlocked(ipAddress)) {

            requestLogService.logRequest(
                    ipAddress, endpoint, httpMethod,
                    403, "BLOCKED");

            response.setStatus(403);
            response.setContentType("application/json");

            response.getWriter().write(
                    "{\"status\":403,\"message\":\"Your IP address is temporarily blocked.\"}");

            return;
        }

        if (!adminEndpoint && !rateLimiterService.isAllowed(ipAddress)) {

            requestLogService.logRequest(
                    ipAddress, endpoint, httpMethod,
                    429, "BLOCKED");

            response.setStatus(429);
            response.setContentType("application/json");

            response.getWriter().write(
                    "{\"status\":429,\"message\":\"Too Many Requests. Please try again later.\"}");

            return;
        }

        filterChain.doFilter(request, response);

        requestLogService.logRequest(
                ipAddress, endpoint, httpMethod,
                response.getStatus(), "ALLOWED");
    }
}
