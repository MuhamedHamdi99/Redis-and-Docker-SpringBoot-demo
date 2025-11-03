# Spring Data Redis Cache — Dockerized Demo

**Project:** `spring-data-redis-cache`  

---

## What is included
spring-data-redis-cache/
├─ pom.xml
├─ Dockerfile
├─ docker-compose.yml
├─ src/
│ └─ main/java/... (Spring Boot app, controller/service/repository/entity)
├─ src/main/resources/application.properties
└─ README.md <-- this file



---

## Requirements (on your machine)
- Docker Desktop installed and running (Windows / Mac / Linux).
- (Optional) curl or Postman for testing HTTP endpoints.

---

## Ports used  
- **App:** `http://localhost:9996` (Spring Boot)
- **MySQL:** host port configured in `docker-compose.yml` (default `3306` unless you changed it)
- **Redis:** host port configured in `docker-compose.yml` (default `6661` → maps to Redis `6379` in container)

> If a host port like `3306` is already used on your machine, change the left side in `docker-compose.yml` (for example `3307:3306`) — instructions below.

---

## Confiure 
You can override defaults using environment variables in `docker-compose.yml`. The app is already configured to connect to services by their Docker service names (`mysql`, `redis`) inside the Docker network.

If you need to change host ports, edit `docker-compose.yml`:
```yaml
ports:
  - "3307:3306"   # maps host 3307 to container 3306 (MySQL)
  - "6661:6379"   # maps host 6661 to container 6379 (Redis)
  - "9996:9996"   # maps host 9996 to container 9996 (app)
  
  
  
---


** Run the project (step-by-step) **
    ---------------------------

1- Open a terminal (PowerShell / CMD / Terminal).

2- Go to project root: cd /path/to/spring-data-redis-cache

3- Start containers (build app image and start services): docker compose up --build  ||  (detached/background): docker compose up --build -d

4-Wait for logs to show the app started:

Started SpringDataRedisCacheApplication
Tomcat started on port 9996 (http)

5-List running containers to verify: docker ps



----------------------
** Test the API (examples) **
   -----------------------
-> Create a user (POST)
curl -s -X POST http://localhost:9996/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Ali","email":"ali@example.com"}' | jq
  
  
-> Response example:
{"id":1,"name":"Ali","email":"ali@example.com"}



-> Get user (GET)
curl http://localhost:9996/users/1

* First GET reads from MySQL and stores result in Redis cache (because of @Cacheable).
* Subsequent GETs for the same id are served from Redis cache (faster).


-> Delete user (DELETE)
curl -X DELETE http://localhost:9996/users/1

* This deletes the user and evicts the cache entry.


