# SecureGate - Secure API Gateway and Rate Limiting System

## Project Overview

SecureGate is a Spring Boot-based API gateway prototype designed to secure incoming API requests, control traffic, monitor API activity and forward authorized requests to a downstream backend service.

## Technologies Used

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- JWT
- REST APIs
- Maven
- Postman
- Python (demonstration backend)

## Key Features

- JWT-based authentication
- Role-based authorization (ADMIN and USER)
- BCrypt password hashing
- IP-based rate limiting
- Maximum 5 requests per IP per 60-second window
- Temporary IP blocking and unblocking
- Automatic IP restriction expiration
- Database-backed request logging
- Administrative monitoring and statistics
- API request forwarding using Spring RestClient
- Backend failure handling and HTTP timeouts
- Environment-based secret configuration

## Architecture

Client / Postman
        |
        v
SecureGate (Spring Boot - Port 8081)
        |
        |-- JWT Authentication
        |-- Role-Based Authorization
        |-- IP Blocking
        |-- Rate Limiting
        |-- Request Forwarding
        |
        |-- MySQL (Request Logs)
        |
        v
Demo Backend (Python - Port 8082)

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | /auth/login | Public |
| GET | /api/hello | Authenticated |
| GET | /api/gateway/products | Authenticated |
| GET | /api/admin/dashboard | ADMIN |
| GET | /api/admin/stats | ADMIN |
| GET | /api/admin/logs | ADMIN |
| POST | /api/admin/block | ADMIN |
| POST | /api/admin/unblock | ADMIN |
| GET | /api/admin/blocked-ips | ADMIN |

## HTTP Status Codes

- 200 - Successful request
- 400 - Invalid input
- 401 - Unauthorized
- 403 - Forbidden or blocked IP
- 429 - Too Many Requests
- 502 - Backend service failure

## Setup Instructions

1. Install Java 17, MySQL and Python.
2. Create a MySQL database named securegate.
3. Create a database user named securegate_user
   with access to the securegate database.
4. Configure the following environment variables:

   - SECUREGATE_DB_PASSWORD
   - SECUREGATE_JWT_SECRET
   - SECUREGATE_AUTH_PASSWORD
   - SECUREGATE_USER_PASSWORD

   The JWT secret must be a Base64-encoded random
   key of at least 32 bytes.

5. Start the demonstration backend:

   python demo-backend/backend.py

6. Start Spring Boot in another terminal:

   .\mvnw.cmd spring-boot:run

7. Test the APIs using Postman.

## Testing

The application was manually tested using PowerShell
and Postman for authentication, authorization, rate
limiting, IP blocking, automatic expiration, request
forwarding and backend recovery.

## Current Limitations

- Rate limiting and IP restrictions use in-memory storage.
- Admin endpoints are exempt from IP blocking and rate limiting.
- Authentication uses two configured demonstration accounts.
- Gateway routing uses a fixed backend destination.
- Statistics cover logged requests, not all incoming traffic.
- This is a learning prototype, not a production-ready gateway.

## Future Enhancements

- Redis-based distributed rate limiting
- Database-backed user management
- Login rate limiting
- Dynamic gateway routing
- Circuit breaker implementation
- Real-time monitoring dashboard
- Docker deployment
- Automated integration testing

## Author

Sakshi Reddy
