# Week 14 - Enterprise Authentication and Security

## Objective
This project implements enterprise-level authentication and secure API access using Spring Boot Security and OAuth2 Resource Server.

## Implemented Requirements
- OAuth2/JWT authentication flow configured
- Secure API access using role-based authorization
- BCrypt password hashing
- AES/GCM encryption utility for sensitive data
- Security headers configured
- Stateless API security
- Security test cases for public, user, and admin APIs
- OWASP dependency vulnerability check plugin configured

## API Endpoints
| Endpoint | Access |
|---|---|
| `GET /api/public/status` | Public |
| `GET /api/user/profile` | OAuth2 token with USER or ADMIN role |
| `GET /api/admin/dashboard` | OAuth2 token with ADMIN role |
| `GET /actuator/health` | Public health check |

## OAuth2 Configuration
Update these environment variables before running with a real OAuth provider such as Okta, Auth0, Azure AD, or Keycloak:

```bash
export OAUTH2_ISSUER_URI=https://your-auth-server/oauth2/default
export OAUTH2_CLIENT_ID=your-client-id
export OAUTH2_CLIENT_SECRET=your-client-secret
```

## Run the Application
```bash
mvn clean spring-boot:run
```

## Run Security Tests
```bash
mvn test
```

## Run Vulnerability Check
```bash
mvn org.owasp:dependency-check-maven:check
```

## Secure Coding Practices Applied
- No hard-coded production secrets
- Passwords are never stored in plain text
- Stateless session policy for APIs
- Role-based authorization for protected resources
- HTTP security headers enabled
- Stack traces disabled in API error responses
