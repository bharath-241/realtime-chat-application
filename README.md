# Realtime Chat Application

## Project Overview
Realtime Chat Application is a Spring Boot based REST API project that allows users to register, login, send messages, create groups, add members to groups, and exchange group messages.

## Features

### User Management
- User Registration
- User Login
- User Status Tracking

### One-to-One Chat
- Send Message
- View Messages

### Group Chat
- Create Group
- Add Members to Group
- View Group Members
- Send Group Messages
- View Group Messages

### Security
- JWT Authentication
- Spring Security Integration

### Database
- PostgreSQL Database
- Spring Data JPA

---

## Technologies Used

- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Security
- JWT
- PostgreSQL
- Maven
- Swagger OpenAPI

---

## Project Structure

src/main/java

├── controller

├── service

├── repository

├── entity

├── dto

├── security

├── websocket

└── config

---

## API Endpoints

### Authentication

| Method | Endpoint |
|----------|------------|
| POST | /api/auth/register |
| POST | /api/auth/login |

### Chat

| Method | Endpoint |
|----------|------------|
| POST | /api/chat/send |
| GET | /api/chat/messages |

### Groups

| Method | Endpoint |
|----------|------------|
| POST | /api/groups |
| POST | /api/groups/{groupId}/members |
| GET | /api/groups/{groupId}/members |

### Group Messages

| Method | Endpoint |
|----------|------------|
| POST | /api/group-messages |
| GET | /api/group-messages/{groupId} |

---

## Database Tables

- users
- messages
- groups
- group_members
- group_messages

---

## Swagger URL

http://localhost:8080/swagger-ui/index.html

---

## How to Run

1. Clone the repository
2. Open in Eclipse IDE
3. Configure PostgreSQL database
4. Update application.properties
5. Run RealtimeChatApplication.java
6. Open Swagger UI
7. Test APIs

---

## Author

Bharath Kumar

Java Developer

Stackly Project Submission
