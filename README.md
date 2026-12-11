# arc. — URL Shortener API

**Shorten, manage, and understand every link you share.** This repository contains the Java backend for the separately deployed `arc.` link-management experience. It provides authenticated URL management, redirects, click analytics, Redis-backed caching and rate limits, and optional Groq-powered insights.

[![Java 17](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![Spring Boot 3.3.2](https://img.shields.io/badge/Spring%20Boot-3.3.2-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-database-4169E1?logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Redis](https://img.shields.io/badge/Redis-cache%20%26%20rate%20limits-DC382D?logo=redis&logoColor=white)](https://redis.io/)
[![Spring AI](https://img.shields.io/badge/Spring%20AI-Groq%20integration-6DB33F?logo=spring&logoColor=white)](https://docs.spring.io/spring-ai/reference/)
[![Maven](https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Docker](https://img.shields.io/badge/Docker-containerized-2496ED?logo=docker&logoColor=white)](https://www.docker.com/)

| | Link |
| --- | --- |
| **Live application** | [shortypie.netlify.app](https://shortypie.netlify.app/dashboard) |
| **Backend API** | [urlshortener-api-3897.onrender.com](https://urlshortener-api-3897.onrender.com) |
| **API documentation** | [Swagger UI](https://urlshortener-api-3897.onrender.com/swagger-ui/index.html) · [OpenAPI JSON](https://urlshortener-api-3897.onrender.com/v3/api-docs) |
| **Repository** | [ManojJeur/UrlShortner](https://github.com/ManojJeur/UrlShortner) |

> **Repository scope:** the frontend is hosted separately on Netlify; this repository contains the Spring Boot API and deployment configuration. The screenshots show the deployed frontend branded `arc.` and are included here to demonstrate the API’s connected product experience. The checked-in Render profile disables Swagger and OpenAPI, so the live documentation links depend on the configuration currently deployed on Render.

## Overview

The service turns long URLs into short, shareable links and gives each account a place to organize those links and inspect their traffic. Users can create generated codes or custom aliases, set an expiration, enable or disable links, and view click trends and dimensions such as country, browser, and device. Optional AI features use recent analytics context to produce summaries, recommendations, alias suggestions, and answers to questions.

The implementation is a single Spring Boot REST application backed by PostgreSQL. Redis provides a short-link cache and fixed-window request limits. The API uses stateless JWT authentication, persists only hashes of refresh tokens, and applies Flyway migrations at startup.

## 🖥️ Application Screenshots

### Landing Page & Authentication

The public landing page introduces link shortening and the account registration flow.

| Landing page |
| --- |
| <img width="1918" height="1012" alt="image" src="https://github.com/user-attachments/assets/bf8f0ce6-94ba-4bb8-908b-fd55aa0ea69f" /> |

| Registration |
| --- |
| <img width="1906" height="1005" alt="image" src="https://github.com/user-attachments/assets/507dd0a0-2790-4a4d-92eb-89ad0e0d0637" /> |
### Dashboard & URL Management

Create short links, request an AI alias suggestion, and manage the links associated with the signed-in account.

| Dashboard overview | 
| --- |
| <img width="1917" height="964" alt="image" src="https://github.com/user-attachments/assets/5b287c6c-8dbd-4853-8c0b-748b20d6e538" /> |

| AI alias suggestion |
| --- |
| <img width="1918" height="958" alt="image" src="https://github.com/user-attachments/assets/cec83cc5-e29d-4042-81f8-ceb7d9650dee" /> |

| Created short link |
| --- |
| <img width="1918" height="1021" alt="image" src="https://github.com/user-attachments/assets/ea2110f7-94f0-43b8-a855-c4144ccccb90" /> |

| Link management |
| --- |
| <img width="1918" height="952" alt="image" src="https://github.com/user-attachments/assets/8a571a1f-6877-4a55-8a84-993e3a6efed3" /> |

### Analytics & Intelligence

Analytics includes click totals, a time series, and top dimensions. The lower view shows the optional AI-generated traffic summary.

| Analytics dashboard |
| --- |
| <img width="1917" height="1017" alt="image" src="https://github.com/user-attachments/assets/9ddf9a04-8e30-4bd3-9e5b-e04808ff8397" /> |

| Analytics breakdown and AI insight |
| --- |
|  <img width="1918" height="1015" alt="image" src="https://github.com/user-attachments/assets/9e7ccd31-e2bd-4b39-bf52-d63ec340896c" /> |

### Settings & API Documentation

Settings provides an API documentation link, while Swagger groups the API operations by controller.

| Account settings |
| --- |
| <img width="1918" height="1024" alt="image" src="https://github.com/user-attachments/assets/ebeb9914-0223-471d-bc31-4df887e09d69" /> |

| URL and authentication operations |
| --- |
| <img width="1614" height="1020" alt="image" src="https://github.com/user-attachments/assets/3e11d052-ac68-4f64-bf7b-6aa5dd449cd1" /> |

| Analytics, AI, reports, and health operations |
| --- |
| <img width="1557" height="1014" alt="image" src="https://github.com/user-attachments/assets/e37bd2f0-62ac-4eca-9ef0-0a4f2072d35c" /> |

## Features

- **Accounts:** registration, login, short-lived access JWTs, and rotating refresh tokens.
- **Link management:** generated short codes, custom aliases, pagination and filtering, updates, status changes, expiration, and deletion.
- **Redirects:** resolve a code and issue an HTTP `302` redirect; click-event recording is attempted alongside the redirect flow.
- **Analytics:** dashboard, daily/weekly/monthly time series, and top URLs, users, countries, browsers, and devices.
- **AI insights:** alias suggestions, traffic summaries, analytics explanations and recommendations, unusual-traffic analysis, marketing insights, and analytics Q&A.
- **Operations:** operational report endpoint and Actuator health checks.
- **Runtime safeguards:** Redis URL cache, Redis-backed request limiting, input validation, centralized API error responses, and ownership checks for URL operations.

## Technology

| Area | Implementation |
| --- | --- |
| Language / runtime | Java 17 |
| Application framework | Spring Boot 3.3.2, Spring Web |
| Security | Spring Security, JWT (JJWT 0.12.6), BCrypt password encoder |
| Persistence | Spring Data JPA / Hibernate, PostgreSQL |
| Cache and request limits | Spring Data Redis, Redis |
| AI | Spring AI 1.1.8 with the OpenAI-compatible Groq API |
| Schema management | Flyway 10.15.0 |
| API documentation | Springdoc OpenAPI 2.6.0 (disabled by the checked-in Render profile) |
| Monitoring | Spring Boot Actuator; health is exposed in the Render profile |
| Tests | JUnit 5 / Spring Boot Test, Spring Security Test, H2, Testcontainers JUnit 1.20.1 |
| Build | Maven |
| Packaging / hosting | Docker multi-stage image; Render blueprint; frontend hosted separately on Netlify |

## Architecture

```mermaid
flowchart LR
    Browser[arc. frontend<br/>Netlify] -->|HTTPS / JSON| API[Spring Boot REST API<br/>Render]
    API --> Security[JWT security<br/>validation and rate limits]
    Security --> Controllers[Controllers and validation]
    Controllers --> Services[Business services]
    Services --> Repositories[Spring Data JPA]
    Repositories --> PG[(PostgreSQL<br/>Flyway-managed schema)]
    Services --> Cache[Redis cache]
    Security --> Limits[Redis fixed-window limits]
    Services --> AI[Spring AI gateway<br/>optional]
    AI --> Groq[Groq API]
    API --> Actuator[Actuator health]
    API -. local / enabled deployments .-> OpenAPI[Springdoc OpenAPI]
```

The application is organized as a modular monolith: controllers handle HTTP, service classes implement business rules, Spring Data repositories access PostgreSQL, and Redis/Groq are external integrations. The frontend is not part of this repository.

## Request Workflows

### Create a short URL

```mermaid
sequenceDiagram
    participant C as Client
    participant S as Security and validation
    participant U as URL service
    participant R as PostgreSQL
    C->>S: POST /api/v1/urls + Bearer access token
    S->>S: Authenticate and validate request
    S->>U: Create for authenticated owner
    U->>R: Check code/alias uniqueness and save URL
    R-->>U: Persisted URL
    U-->>C: 201 Created with short URL
```

### Redirect and click tracking

```mermaid
sequenceDiagram
    participant B as Browser
    participant API as URL controller
    participant Redis
    participant DB as PostgreSQL
    B->>API: GET /api/v1/r/{shortCode}
    API->>Redis: Resolve cached destination when present
    alt Cache miss
        API->>DB: Load and validate short URL
        DB-->>API: Destination and status
        API->>Redis: Cache entry with configured TTL
    end
    API->>DB: Update click count during resolution
    API->>DB: Attempt to record click event and request metadata
    API-->>B: 302 Found with Location header
```

The redirect controller catches click-event recording failures so they do not prevent a valid redirect. The current implementation still performs database work for click counts and click-event analytics, so Redis caching does not make redirect handling database-independent.

### Refresh token rotation

```mermaid
sequenceDiagram
    participant C as Client
    participant A as Auth service
    participant DB as PostgreSQL
    C->>A: POST /api/v1/auth/refresh with refresh token
    A->>A: Validate JWT and SHA-256 hash token
    A->>DB: Find matching stored hash
    A->>DB: Revoke old token
    A->>A: Issue access token and new refresh token
    A->>DB: Store hash of new refresh token
    A-->>C: New token pair
```

## Data Model

```mermaid
erDiagram
    USERS ||--o{ REFRESH_TOKENS : owns
    USERS ||--o{ SHORT_URLS : creates
    USERS ||--o{ CLICK_EVENTS : attributed_to
    SHORT_URLS ||--o{ CLICK_EVENTS : receives
    USERS {
        bigint id PK
        string email UK
        string password
        string role
        boolean enabled
    }
    REFRESH_TOKENS {
        bigint id PK
        bigint user_id FK
        string token_hash UK
        timestamp expires_at
        boolean revoked
    }
    SHORT_URLS {
        bigint id PK
        bigint created_by_id FK
        string short_code UK
        string original_url
        string custom_alias
        bigint click_count
        boolean enabled
        timestamp expires_at
    }
    CLICK_EVENTS {
        bigint id PK
        bigint short_url_id FK
        bigint created_by_id FK
        string country
        string browser
        string device
        timestamp clicked_at
    }
```

Flyway migrations are in `src/main/resources/db/migration`: V1 creates authentication tables, V2 short URLs, V3 click events, and V4 adds management/analytics indexes. Indexes cover lookup and reporting fields including short code, owner, expiration, enabled status, alias, creation time, click time, country, browser, and device.

## API Reference

All application routes use the `/api/v1` prefix. Protected endpoints require `Authorization: Bearer <access-token>`. Registration, login, refresh, health, and short-code redirects are configured as public routes. The API returns standard success/error envelopes for JSON operations.

### Authentication

| Method | Endpoint | Purpose | Auth |
| --- | --- | --- | --- |
| `POST` | `/api/v1/auth/register` | Create account and issue tokens | Public |
| `POST` | `/api/v1/auth/login` | Authenticate and issue tokens | Public |
| `POST` | `/api/v1/auth/refresh` | Rotate refresh token and issue a new pair | Public |

### URL management

| Method | Endpoint | Purpose | Auth |
| --- | --- | --- | --- |
| `POST` | `/api/v1/urls` | Create a short URL, optionally with alias/expiration | Required |
| `GET` | `/api/v1/urls` | List/search/filter the current user’s URLs | Required |
| `PATCH` | `/api/v1/urls/{shortUrlId}` | Update URL details | Required; owner only |
| `PATCH` | `/api/v1/urls/{shortUrlId}/status` | Enable or disable a URL | Required; owner only |
| `DELETE` | `/api/v1/urls/{shortUrlId}` | Delete a URL | Required; owner only |
| `GET` | `/api/v1/r/{shortCode}` | Resolve and redirect to destination | Public |

### Analytics

All analytics routes require authentication. The exact query parameters and defaults are documented in Swagger when API documentation is enabled.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `GET` | `/api/v1/analytics/dashboard` | Dashboard totals and grouped trends |
| `GET` | `/api/v1/analytics/daily` | Daily clicks |
| `GET` | `/api/v1/analytics/weekly` | Weekly clicks |
| `GET` | `/api/v1/analytics/monthly` | Monthly clicks |
| `GET` | `/api/v1/analytics/top-countries` | Clicks by country |
| `GET` | `/api/v1/analytics/top-browsers` | Clicks by browser |
| `GET` | `/api/v1/analytics/top-devices` | Clicks by device |
| `GET` | `/api/v1/analytics/top-urls` | Most-clicked short URLs |
| `GET` | `/api/v1/analytics/top-users` | Most active link owners |

### AI, operations, and health

| Method | Endpoint | Purpose | Auth |
| --- | --- | --- | --- |
| `POST` | `/api/v1/ai/aliases/suggestions` | Suggest URL aliases | Required |
| `GET` | `/api/v1/ai/traffic/summary` | Summarize recent traffic | Required |
| `GET` | `/api/v1/ai/analytics/explain` | Explain analytics | Required |
| `GET` | `/api/v1/ai/analytics/recommendations` | Generate recommendations | Required |
| `POST` | `/api/v1/ai/analytics/questions` | Answer an analytics question | Required |
| `GET` | `/api/v1/ai/traffic/unusual` | Analyze unusual traffic | Required |
| `GET` | `/api/v1/ai/marketing/insights` | Generate marketing insights | Required |
| `GET` | `/api/v1/reports/operations` | Operational counters and token report | Required |
| `GET` | `/api/v1/health` | Application health response | Public |
| `GET` | `/actuator/health` | Spring Boot health probe | Public; exposed in Render profile |

## Authentication & Security

- The service is stateless and authenticates protected API calls with signed JWT bearer access tokens.
- The default access-token lifetime is 900 seconds (15 minutes); refresh tokens default to 1,209,600 seconds (14 days). Both are configurable.
- Refresh tokens are SHA-256 hashed before persistence. A refresh request validates the token, looks up its hash, revokes the old record, and stores a hash for its replacement.
- Passwords are stored as password hashes using Spring Security’s configured password encoder.
- URL list and mutation operations use the authenticated account identity; mutation lookups constrain records by owner.
- Redis-backed rate limits apply to authentication, URL creation, and redirects. Defaults are 10, 30, and 120 requests per 60-second window, respectively; tune these for the deployment and traffic pattern.
- CORS allows the deployed frontend origin and local development origins by default. Override `APP_CORS_ALLOWED_ORIGINS` for another frontend origin.
- Production secrets belong in the host’s secret/environment-variable manager. Do not commit JWT secrets, database credentials, Redis URLs, or Groq keys.

## Redis & Runtime Behavior

Short URL cache entries use the key prefix `short_url:cache:` followed by the short code. The default cache TTL is 3,600 seconds (one hour), bounded by a link’s expiration when applicable. URL mutations evict affected cache entries. A cache miss falls back to PostgreSQL, validates status/expiry, and populates Redis.

Rate-limit counters use separate keys for authentication, URL creation, and redirects. The limiter increments a Redis counter and sets its expiry when creating the window. Because Redis is part of the service’s required runtime configuration, local and hosted deployments need a reachable Redis-compatible service.

The analytics service currently loads click events for a requested period and aggregates them in application memory. This is straightforward for the present feature set, but larger histories or traffic volumes may call for database-side aggregation, retention/partitioning, and load testing before scaling up.

## AI Integration

AI is optional and disabled by default for local configuration. When enabled, the application prepares summaries from its own analytics/reporting data, constructs task-specific prompts, and asks Spring AI’s chat client to map the answer into response DTOs. It connects to Groq through Groq’s OpenAI-compatible API; there is no vector database or retrieval-augmented generation pipeline in this repository.

The supported tasks are alias suggestions, traffic summaries, analytics explanations, recommendations, unusual-traffic analysis, marketing insights, and natural-language analytics questions. AI calls are isolated behind `SpringAiGateway`; unavailable or misconfigured chat services produce a service-unavailable API response. Set `APP_AI_ENABLED=false` to keep the rest of the application available without AI.

## Project Layout

```text
src/main/java/com/project/urlshortener/
├── ai/            Groq/Spring AI gateway and AI integrations
├── cache/         Redis URL cache and rate limiter
├── config/        Spring, JWT, Redis, CORS, and Render configuration
├── controller/    REST controllers
├── dto/           Request and response models
├── entity/        JPA entities
├── exception/     Domain exceptions and global error handling
├── filter/        Request rate-limit filter
├── repository/    Spring Data repositories
├── security/      JWT authentication and security handlers
├── service/       Service contracts and implementations
├── util/          URL, token, and request metadata helpers
└── specification/ URL search predicates
src/main/resources/
├── application.properties
├── application-render.properties
└── db/migration/  Flyway SQL migrations
src/test/java/      Unit and MVC/controller tests
docs/images/        Supplied product screenshots used in this README
```

## Run Locally

### Requirements

- Java 17
- Docker Desktop with Docker Compose (for local PostgreSQL and Redis)
- Maven 3.9+ if building outside the Maven wrapper/container (the repository currently has no wrapper scripts)

### 1. Start PostgreSQL and Redis

From the repository root:

```bash
docker compose up -d postgres redis
```

Compose provisions PostgreSQL 16 on port `5432` with database/user/password `urlshortener` and Redis 7 on port `6379`. These credentials are for local development only.

### 2. Configure local environment

The default datasource and Redis settings match `compose.yaml`. Set the public base URL to the application’s local port so generated links point back to the API:

**PowerShell**

```powershell
$env:APP_BASE_URL = "http://localhost:10000"
```

**macOS / Linux**

```bash
export APP_BASE_URL=http://localhost:10000
```

Optional Groq setup (PowerShell shown):

```powershell
$env:APP_AI_ENABLED = "true"
$env:SPRING_AI_MODEL_CHAT = "openai"
$env:GROQ_API_KEY = "your-groq-api-key"
```

Groq settings default to `https://api.groq.com/openai` and model `openai/gpt-oss-120b`. Never put a real API key in a committed file.

### 3. Start the API

```bash
mvn spring-boot:run
```

Spring uses the `local` profile by default, validates the schema, and applies Flyway migrations. The server listens on port `10000` by default. With local configuration, browse to [http://localhost:10000/swagger-ui/index.html](http://localhost:10000/swagger-ui/index.html) and [http://localhost:10000/actuator/health](http://localhost:10000/actuator/health).

### 4. Run the test suite

```bash
mvn test
```

The tests include controller/MVC tests, service tests, Redis component tests, anomaly-detection tests, and global exception-handler tests. The current suite uses mocks and MVC test slices; no test class currently starts a Testcontainers instance or uses H2 for a persistence integration test. H2 and Testcontainers are declared as test dependencies, but are not currently exercised by these tests. No coverage percentage is claimed.

## Docker

The Dockerfile uses Maven with Temurin 17 to build the JAR, then copies the artifact into a smaller Temurin 17 JRE image. The runtime process uses an unprivileged `spring` user and listens on port `10000` by default.

```bash
docker build -t arc-urlshortener-api .
docker run --rm -p 10000:10000 \
  -e DB_URL=postgresql://host.docker.internal:5432/urlshortener \
  -e DB_USERNAME=urlshortener \
  -e DB_PASSWORD=urlshortener \
  -e REDIS_URL=redis://host.docker.internal:6379 \
  -e APP_BASE_URL=http://localhost:10000 \
  -e JWT_SECRET=replace-with-a-long-random-secret \
  arc-urlshortener-api
```

The example expects PostgreSQL and Redis to be accessible from the container host. For Render, the checked-in `render.yaml` provisions a web service, PostgreSQL database, and Redis-compatible Key Value service and wires connection settings into the app.

## Deployment

### Render backend

`render.yaml` defines a Docker web service, PostgreSQL, and Key Value service. The `render` Spring profile requires `JWT_SECRET`, uses host-provided database/Redis connection values, disables OpenAPI/Swagger, hides health details, and exposes only the health actuator endpoint. Render checks `/actuator/health`.

For a deployment:

1. Connect the repository to Render as a Blueprint.
2. Review the service and database plans in `render.yaml`; its current plans are free-tier demonstration defaults.
3. Provide `GROQ_API_KEY` in the Render service’s secret environment settings if AI is enabled.
4. Check that `APP_BASE_URL` points to the public API URL used to form short links.
5. Confirm database backups/retention and operational limits suitable for the data you need to keep.
6. After deploy, check the health endpoint. OpenAPI/Swagger needs to be enabled explicitly if you want public docs in the Render profile.

Render free services and free managed resources have provider-specific sleep, capacity, persistence, and availability limits that can change. Check Render’s current plan terms before using the service for production traffic. The repository does not configure an external backup policy or a multi-instance deployment.

### Netlify frontend

The frontend is deployed separately at [shortypie.netlify.app](https://shortypie.netlify.app/dashboard). Configure its API base URL to the deployed backend and ensure the backend CORS allowlist includes the frontend’s origin. Frontend source and build/deploy instructions are outside this repository.

## Tests

The repository contains focused tests for URL, authentication, analytics, AI insights, reporting and refresh-token cleanup services; MVC/controller behavior; Redis cache and rate-limiter components; anomaly detection; and global exception handling. The current tests use mocks and MVC test slices: no checked-in test class uses H2 for persistence integration or starts a Testcontainers container. Both H2 and Testcontainers JUnit are declared in `pom.xml`, but they are not currently used by the test classes. This README does not assert a coverage level.

## Engineering Decisions

| Decision | Reason in this application |
| --- | --- |
| PostgreSQL + JPA | Relational ownership, refresh-token, short-link, and click-event data with transactions and indexed queries |
| Flyway migrations | Keep schema evolution versioned and apply changes reproducibly at startup |
| JWT access + rotating refresh tokens | Stateless API access while retaining database-backed refresh revocation; token hashes reduce exposure if token rows are read |
| Redis | Reuse hot redirect mappings and keep rate counters outside application memory |
| Optional Spring AI/Groq | Add analytics-aware suggestions and summaries without requiring AI for core URL workflows |
| Single Spring Boot service | Keep deployment and domain flows simple for this project while preserving clear package boundaries |
| Docker multi-stage build | Build with Maven and ship a Java runtime image running as a non-root user |

## Future Improvements

- Add database-side analytics aggregation and load tests using realistic click volumes.
- Add a documented backup/restore procedure and retention policy for click events.
- Add CI automation for build, tests, and container image checks.
- Add pagination/retention guardrails for analytics queries as event volume grows.
- Document frontend source and deployment independently if it becomes part of this repository.

## Author

**Manoj Jeur** — Computer Science & Business Systems student and Java Backend Developer.

[GitHub](https://github.com/ManojJeur) · [LinkedIn](https://www.linkedin.com/in/manoj-jeur-3845b02b0/) · [LeetCode](https://leetcode.com/u/manoj_jeur045/)

Built to explore secure API design, persistence, caching, analytics, and practical AI integrations in a deployable backend project.
