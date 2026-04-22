
Guardrail API System(Spring Boot + Redis)

Overview

This project implements a guardrail-based backend system designed to prevent bot abuse, control system load, and ensure fair usage under high concurrency.
The system uses Redis as a real-time control layer to enforce strict rules (guardrails) before allowing data persistence in PostgreSQL.


Tech Stack

- Java 17
- Spring Boot 3.x
- Spring Data JPA
- PostgreSQL
- Redis (Spring Data Redis)
- Docker (for local setup)
- JMeter (for concurrency testing)
- Postman (API testing)

---

System Architecture

Client
  ↓
Controller (REST API)
  ↓
Service Layer
  ↓
Guardrail Layer (Redis)
  ↓
PostgreSQL (Data Storage)
  ↓
Notification Engine (Redis + Scheduler)



Core Features

1. Virality Score Engine (Redis आधारित)
- Bot Reply → +1
- Human Comment → +50
- Like → +20
- Stored and updated in Redis using atomic operations

2. Bot Limit Guardrail (Horizontal Cap)
- Each post allows maximum 100 bot replies
- Implemented using Redis "INCR"
- Ensures thread-safe concurrent handling

3. Depth Control (Vertical Cap)
- Maximum comment depth allowed = 20
- Prevents infinite nested threads

4. Cooldown Mechanism
- A bot cannot interact with the same user within 10 minutes
- Implemented using Redis TTL keys

5. Notification Engine
- Immediate notification only once in 15 minutes
- Further interactions are queued in Redis
- Scheduler batches notifications

6. Scheduler (Batch Processing)
- Runs every 5 minutes
- Processes queued notifications
- Prevents notification spam


Concurrency & Load Testing

Tool Used:
- Apache JMeter

Test Scenario:
- Sent 200 concurrent bot requests to the same post

Expected Behavior:
- Only 100 bot comments allowed
- Remaining requests rejected with HTTP 429

Redis Test :

- [JMeter Results](images/)
- Redis ensured atomic increment
- System maintained consistency under load


Redis Keys Used

post:{id}:bot_count
post:{id}:virality_score
cooldown:bot_{id}:human_{id}
user:{id}:pending


API Endpoints

Create Post
POST /api/posts

Add Comment
POST /api/posts/{postId}/comments

Like Post
POST /api/posts/{postId}/like


 How to Run the Project

1. Clone the Repository
git clone <your-repo-link>
cd project

2. Start Dependencies (Redis + PostgreSQL)
docker-compose up -d

3. Run Application
mvn spring-boot:run


Testing

Postman
- Import provided Postman collection
- Test all endpoints

JMeter
- Use provided ".jmx" file
- Validate concurrency behavior


 Project Structure

src/
 ├── controller/
 ├── service/
 ├── repository/
 ├── entity/
 ├── config/
 └── exception/


Design Decisions

- Redis used for atomic operations and distributed state
- PostgreSQL used as source of truth
- Guardrails applied before DB write
- System is stateless and scalable

Key Learnings

- Handling race conditions using Redis
- Designing guardrails for system protection
- Implementing TTL-based rate limiting
- Managing high concurrency safely


Future Improvements

- Add authentication (JWT)
- Distributed deployment (Kubernetes)
- Monitoring (Prometheus + Grafana)


Submission Includes

- Source Code (Spring Boot)
- Docker setup
- Postman Collection
- JMeter Test Plan
- README documentation


