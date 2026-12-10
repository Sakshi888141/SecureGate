package com.securegate.securegate.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "request_logs")
public class RequestLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ipAddress;
    private String endpoint;
    private String httpMethod;
    private int statusCode;
    private String requestStatus;
    private LocalDateTime timestamp;

    public RequestLog() {
    }

    public RequestLog(String ipAddress, String endpoint,
                      String httpMethod, int statusCode,
                      String requestStatus) {

        this.ipAddress = ipAddress;
        this.endpoint = endpoint;
        this.httpMethod = httpMethod;
        this.statusCode = statusCode;
        this.requestStatus = requestStatus;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
