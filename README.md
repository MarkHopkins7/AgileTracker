# Agile Tracker

A REST API for a Jira-style agile project management tool, built with Spring Boot. It manages users, projects, sprints and issues, and is secured with JWT authentication and role-based access control.

> **Status: in progress.** The core API works. See [Roadmap](#roadmap) for what's still planned.

## Tech stack

- **Java 21**, **Spring Boot 4**
- **Spring Security** with stateless **JWT** authentication (jjwt)
- **Spring Data JPA / Hibernate** with **MySQL**
- **Flyway** for database migrations
- **MapStruct** for DTO mapping, **Lombok**, **Bean Validation**
- **Maven**

## Features

- **Users:** sign up, search, update profile, change roles (admin only), soft delete
- **Projects:** create, search, filter by owner, update, soft delete
- **Sprints:** create, search, update with status and date-range validation, soft delete
- **Issues:** create, list (optionally by sprint), update, change status, type or priority, soft delete
- **Authentication:** login returns a JWT access token, and a refresh token is set as an HttpOnly cookie
- **Authorization:** role-based rules on write endpoints, plus method-level checks (users can delete only their own account unless they're an admin)
- **Business rules:** users who own projects and projects with active sprints can't be deleted
- **Consistent errors:** a global exception handler returns structured JSON error responses with validation details

## Architecture

The code is organized by feature. Each feature package contains its entity, controller, service, repository, mapper, DTOs and exceptions:

```
src/main/java/com/markhopkins/agiletracker/
├── user/         # users and roles
├── project/      # projects
├── sprint/       # sprints
├── issue/        # issues
├── comment/      # comments (entity only, in progress)
├── security/     # login, JWT service and filter
├── config/       # Spring Security and JWT configuration
├── exception/    # global exception handler and shared exceptions
└── validation/   # validation groups (OnCreate, OnUpdate)
```

Records are soft-deleted (`is_deleted` and `deleted_at`) instead of being removed from the database.

## Getting started

### Prerequisites

- Java 21
- MySQL 8 running on `localhost:3306`

### 1. Create the database

```sql
CREATE DATABASE agile_tracker;
```

Flyway creates the tables and loads sample data the first time the app starts.

### 2. Set environment variables

| Variable | Description |
|---|---|
| `DB_PASSWORD` | Password for the MySQL `root` user |
| `JWT_SECRET` | Random string of at least 32 characters used to sign tokens |

To generate a JWT secret in PowerShell:

```powershell
$b = New-Object byte[] 32; [Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($b); [Convert]::ToBase64String($b)
```

The database URL and username default to `jdbc:mysql://localhost:3306/agile_tracker` and `root` (see `src/main/resources/application.yaml`).

### 3. Run the app

```bash
./mvnw spring-boot:run
```

The API runs at `http://localhost:8080`.

### 4. Log in

Flyway loads sample users. They all use the password `Password1`:

| Email | Role |
|---|---|
| `admin@example.com` | `ADMIN` |
| `sarah.johnson@example.com` | `PRODUCT_MANAGER` |
| `mark.torres@example.com` | `ENGINEER` |
| `viewer@example.com` | `VIEWER` (read-only) |

```http
POST /api/auth/login
Content-Type: application/json

{ "email": "admin@example.com", "password": "Password1" }
```

The response contains a token:

```json
{ "token": "eyJhbGciOi..." }
```

Send it with every other request:

```
Authorization: Bearer <token>
```

You can also create your own account. Sign-up is the only endpoint that doesn't require a token:

```http
POST /api/users
Content-Type: application/json

{ "name": "Jane Doe", "email": "jane@example.com", "password": "Password1" }
```

New users get the read-only `VIEWER` role. An admin can change it with `PATCH /api/users/{id}/role`. Roles are stored in the token, so log in again after a role change.

> The sample accounts and their shared password are for local development only.

### Optional: Flyway CLI

The app runs migrations automatically on startup. If you have the Flyway CLI installed, you can also manage the database from the project root, which uses the settings in `flyway.conf`. Set the `FLYWAY_PASSWORD` environment variable to your MySQL password first.

```bash
flyway info      # show migration status
flyway migrate   # apply new migrations
flyway clean     # drop all tables (deletes all data)
```

## API overview

All endpoints except login, logout and sign-up require an `Authorization: Bearer <token>` header.

### Auth

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/auth/login` | Log in and get an access token |
| `POST` | `/api/auth/logout` | Clear the refresh-token cookie |

### Users

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/users` | List users (optional `?keyword=` search by name) |
| `GET` | `/api/users/{id}` | Get a user |
| `POST` | `/api/users` | Sign up (no token required) |
| `PATCH` | `/api/users/{id}` | Update name or email |
| `PATCH` | `/api/users/{id}/role` | Change a user's role (admin only) |
| `DELETE` | `/api/users/{id}` | Delete your own account (admins can delete any) |

### Projects

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/projects` | List projects (optional `?keyword=` search by name) |
| `GET` | `/api/projects/{id}` | Get a project |
| `GET` | `/api/projects/owner/{id}` | List projects owned by a user |
| `POST` | `/api/projects` | Create a project |
| `PATCH` | `/api/projects/{id}` | Update a project |
| `DELETE` | `/api/projects/{id}` | Delete a project |

### Sprints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/sprints` | List sprints (optional `?keyword=` search by name) |
| `GET` | `/api/sprints/{id}` | Get a sprint |
| `POST` | `/api/sprints` | Create a sprint |
| `PATCH` | `/api/sprints/{id}` | Update a sprint |
| `DELETE` | `/api/sprints/{id}` | Delete a sprint |

### Issues

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/issues` | List issues (optional `?sprintId=` filter) |
| `GET` | `/api/issues/{id}` | Get an issue |
| `POST` | `/api/issues` | Create an issue |
| `PATCH` | `/api/issues/{id}` | Update an issue |
| `PATCH` | `/api/issues/{id}/status` | Change status |
| `PATCH` | `/api/issues/{id}/type` | Change type |
| `PATCH` | `/api/issues/{id}/priority` | Change priority |
| `DELETE` | `/api/issues/{id}` | Delete an issue |

Deletes are soft deletes: records are marked as deleted and hidden from results.

### Roles

| Role | Access |
|---|---|
| `ADMIN` | Full access, including changing user roles |
| `PRODUCT_MANAGER`, `ENGINEER` | Read and write access |
| `VIEWER` | Read-only |

### Allowed values

- **Issue status:** `TODO`, `IN_DEV`, `QA`, `CODE_REVIEW`, `PRODUCTION`
- **Issue type:** `TASK`, `BUG`, `STORY`, `EPIC`
- **Issue priority:** `LOW`, `MEDIUM`, `HIGH`, `CRITICAL`
- **Sprint status:** `PLANNED`, `ACTIVE`, `COMPLETED`

## Roadmap

- [ ] Refresh-token endpoint
- [ ] Comments API
- [ ] Project membership (adding users to projects)
- [ ] Pagination for list endpoints
- [ ] Unit and integration tests
