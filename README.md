# API Rate Limiter 🚀

## 📌 Overview
A scalable API Rate Limiter built using Java, Spring Boot, and Redis to prevent API abuse by limiting requests per user/IP.

This project simulates real-world backend systems used in high-traffic applications like payment systems and SaaS platforms.

---

## ⚙️ Features
- Limit requests per IP
- Redis-based distributed rate limiting
- Sliding window logic
- HTTP 429 (Too Many Requests) handling
- Interceptor-based clean architecture
- Configurable rate limits (no hardcoding)
- Logging for monitoring and debugging

---

## 🧠 Architecture
- Client → Interceptor → Controller
- Rate limiting handled using Redis (shared state)
- TTL-based window for request tracking

---

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Redis (Docker)
- Maven

---

## 🚀 How to Run

1. Start Redis using Docker
```bash
docker run -d -p 6379:6379 redis
```
2. Run Spring Boot Application
3. Test API: http://localhost:8080/api/test

---

## 📊 Sample Response
```json
{
"timestamp": "2026-03-31T16:57:03",
"status": 429,
"error": "Too Many Requests",
"message": "Rate limit exceeded. Try again later.",
"path": "/api/test"
}
```

---

## 🎯 Future Improvements
- JWT-based rate limiting (per user)
- Dashboard for monitoring API usage
- CI/CD integration using Jenkins

---

# 💣 Why This Version is Better

| Upgrade | Impact |
|--------|-------|
| Added architecture | Shows system design 🧠 |
| Better formatting | Looks professional |
| Added real-world context | Impresses interviewer |
| Clean commands | Easy to run |
