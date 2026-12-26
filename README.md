# Spring Boot with Redis Cache and Docker

A small Spring Boot API that stores users in MySQL and caches them in Redis. Docker Compose starts the whole stack with one command.

## What it shows

- `@Cacheable`, `@CachePut`, and `@CacheEvict` with a Redis cache
- A multi-stage Docker build
- Docker Compose running the app, MySQL, and Redis together

## Tech stack

- Java 17, Spring Boot 3.5
- Spring Data JPA, Spring Data Redis
- MySQL 8, Redis
- Docker, Docker Compose

## Run it

You only need Docker.

1. Create a `.env` file in the project root:
   ```
   DB_PASSWORD=choose_a_password
   ```
2. Start the stack:
   ```bash
   docker compose up --build
   ```

| Service | Address on your machine |
| --- | --- |
| App | `http://localhost:9996` |
| MySQL | `localhost:3307` |
| Redis | `localhost:6661` |

## Try the API

```bash
# Create a user
curl -X POST http://localhost:9996/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Ali","email":"ali@example.com"}'

# Get the user
curl http://localhost:9996/users/1

# Delete the user and its cache entry
curl -X DELETE http://localhost:9996/users/1
```

## How the cache works

| Request | What happens |
| --- | --- |
| `POST /users` | Saves to MySQL and puts the user in the cache |
| `GET /users/{id}` | Reads from Redis, or from MySQL if the user is not cached |
| `DELETE /users/{id}` | Deletes from MySQL and evicts the cache entry |
