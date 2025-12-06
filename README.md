## Spring Boot Role-Based Authentication & Authorization (JWT + Spring Security)

This project is a JWT-based authentication and authorization system built with Spring Boot, featuring:

1) User registration & login
2) JWT issuance & validation
3) Role management (Admin Only)
4) Method-level security using @PreAuthorize
5) Admin-only endpoints
6) MySQL database integration
7) Clean layered architecture MVC (Controller → Service → Repository)

## Tech Stack

Java 17+, 
Spring Boot 3.x, 
Spring Security 6, 
JWT (io.jsonwebtoken jjwt), 
MySQL, 
Hibernate / JPA

## Project Features
1) Authentication
2) Register user
3) Login user
4) Generate JWT token
5)Validate JWT in every request via JwtAuthFilter
6) Role Management (Admin Only)
7) Create roles → POST /api/roles
8) Assign role to user → POST /api/roles/assign/{email}/{roleName}
9) Protected using: @PreAuthorize("hasRole('ADMIN')")
10) Admin-Only Endpoint : GET /api/admin/stats
11) Returns mock statistics (total users, last login, etc.)
12) Only accessible by users having role ROLE_ADMIN

## Setup Instructions (Local Development)
1) Clone the repo
  git clone https://github.com/rakeshrkhub/VisitlyProject.git
  cd VisitlyProject
2) Configure MySQL Database (DB credential)
  Create a database or allow the app to create it automatically.

3) Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/rakeshdb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=<UserName>
spring.datasource.password=<Password>
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# For Set JWT Secret Key

jwt.secret=some-long-256-bit-secret-key-here-1234567890
jwt.expiration=86400000
Use at least 32 characters (required by HS256).

## Run the Project

Using Maven:
mvn spring-boot:run
Or using IDE → Run Application


## How Authentication Works (Design Decisions)
# JWT Token Logic

On login, a JWT is generated containing:

User email
Roles
Expiry timestamp
JWT is stored on client-side (Postman / Frontend)

# Processing Each Request

Every request passes through JwtAuthFilter:
Reads Authorization: Bearer <token>
Validates signature using secretKey
Extracts email from token
Loads user from DB using UserDetailsService
Injects user roles into Spring Security context

# This allows method-level security:
@PreAuthorize("hasRole('ADMIN')")


## Design Assumptions

A user can have multiple roles
Admin creates roles (USER, ADMIN)
Only ADMIN can assign roles
Token must be included on every protected request
Include this token in Postman:
Authorization → Bearer <token>



Create ADMIN role

Assign ADMIN role to your user
Hit /api/admin/stats with token
Observe role-based restrictions & 403 errors working
