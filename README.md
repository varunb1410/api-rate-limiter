# 🚀 API Rate Limiting and Monitoring System

A backend application developed using **Java Spring Boot** that controls API usage by limiting the number of requests a user can make within a specific time period. The system also monitors and logs API requests to help prevent API abuse and improve backend reliability.

---

## 📌 Project Overview

This project simulates a real-world backend feature commonly used in enterprise applications. Every registered user receives a unique API key, which is required to access protected APIs. The application tracks each API request and restricts users who exceed the configured request limit.

---

## ✨ Features

- User Registration
- Automatic API Key Generation
- RESTful APIs using Spring Boot
- API Request Logging
- Rate Limiting (5 requests per minute)
- MySQL Database Integration
- Layered Architecture (Controller, Service, Repository)

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Git & GitHub
- Postman

---

## 📂 Project Structure

```
src
 └── main
     ├── java
     │    └── com.varun.api_rate_limiter
     │          ├── controller
     │          ├── model
     │          ├── repository
     │          ├── service
     │          └── ApiRateLimiterApplication
     │
     └── resources
          └── application.properties
```

---

## ⚙️ How It Works

1. Register a user using the `/api/register` endpoint.
2. The system generates a unique API key.
3. Send the API key in the request header.
4. Every request is recorded in the database.
5. Users can make up to **5 requests per minute**.
6. Requests exceeding the limit are rejected.

---

## 📮 API Endpoints

### Register User

```
POST /api/register
```

Request Body

```json
{
  "name": "Varun",
  "email": "varun@gmail.com"
}
```

---

### Access Protected API

```
GET /api/data
```

Header

```
API_KEY: <your_api_key>
```

---

## 🗄️ Database Tables

### users

| Column |
|---------|
| id |
| name |
| email |
| api_key |

### api_logs

| Column |
|---------|
| id |
| api_key |
| endpoint |
| request_time |

---

## 📷 Sample Response

```json
{
  "id": 1,
  "name": "Varun",
  "email": "varun@gmail.com",
  "apiKey": "2cb805b5-0c8e-444b-8b17-bc6067e48885"
}
```

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Building REST APIs using Spring Boot
- Database integration with MySQL
- Implementing API rate limiting logic
- Request logging and monitoring
- Using Spring Data JPA
- Git and GitHub version control

---

## 🚀 Future Enhancements

- JWT Authentication
- Role-Based Access Control (RBAC)
- Redis-based Rate Limiting
- Admin Dashboard for API Monitoring
- Docker Deployment
- Swagger API Documentation

---

## 👨‍💻 Author

**Varun Bhuvanagiri**

GitHub: https://github.com/varunb1410
