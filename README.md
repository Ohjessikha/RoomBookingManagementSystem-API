# Room Booking Management System – API

Backend API for the FSD-12 Room Booking Management System assignment.

## Current implementation scope

This repository currently implements the **authentication and user layer only**.

- User registration and login
- JWT-based stateless authentication
- BCrypt password hashing
- USER and ADMIN roles
- Protected user profile endpoint
- ADMIN-only user listing endpoint
- MongoDB persistence

Room management and room booking endpoints are intentionally not implemented yet.

## Technology stack

- Java 21
- Spring Boot 3.5.7
- Spring Security
- Spring Data MongoDB
- MongoDB Atlas
- JWT (JJWT)
- Maven
- Docker / Render

## Package

`com.roombookingmanagementsystem`

## Roles and permissions

| Role | Permissions |
|---|---|
| USER | Register, log in, view own profile |
| ADMIN | Log in, view all registered users |

Public registration always creates a `USER`. Do not accept a role from the registration request. Create/promote an ADMIN through a controlled database operation; never expose public ADMIN registration.

## API endpoints

Base URL locally: `http://localhost:8080`

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/api/auth/register` | Create a USER account | Public |
| POST | `/api/auth/login` | Verify credentials and return a JWT | Public |
| GET | `/api/users/me` | Get the authenticated user's profile | USER / ADMIN |
| GET | `/api/admin/users` | List all registered users | ADMIN only |

### Register

`POST /api/auth/register`

Request:
```json
{
  "name": "Jessika",
  "email": "jessika@example.com",
  "password": "StrongPass123"
}
```

A successful response returns the created user's public details and a JWT. Password hashes are never returned.

### Login

`POST /api/auth/login`

Request:
```json
{
  "email": "jessika@example.com",
  "password": "StrongPass123"
}
```

The response contains a JWT. Send it on protected requests:

`Authorization: Bearer <your-token>`

### Get my profile

`GET /api/users/me`

Requires a valid JWT. Returns only the profile associated with that token.

### List users (ADMIN)

`GET /api/admin/users`

Requires a valid JWT belonging to an ADMIN.

## MongoDB collection

### `users`

| Field | Type | Notes |
|---|---|---|
| `_id` | ObjectId/String | MongoDB document identifier |
| `name` | String | User's display name |
| `email` | String | Unique, stored in lowercase |
| `password` | String | BCrypt password hash |
| `role` | String | `USER` or `ADMIN` |
| `createdAt` | Date | Account creation timestamp |

The email field has a unique index. MongoDB Atlas is used so data persists outside the application process.

## Run locally

### Prerequisites

- JDK 21
- Maven 3.9+
- MongoDB Atlas database
- Git

### 1. Configure environment variables

Set these environment variables in your terminal (PowerShell example):

```powershell
$env:MONGODB_URI="mongodb+srv://USERNAME:PASSWORD@YOUR-CLUSTER/roombooking?retryWrites=true&w=majority"
$env:JWT_SECRET="REPLACE_WITH_BASE64_SECRET"
$env:PORT="8080"
```

Generate a secure Base64 JWT secret with:

```powershell
$key = New-Object byte[] 32
[System.Security.Cryptography.RandomNumberGenerator]::Fill($key)
[Convert]::ToBase64String($key)
```

Use the generated value as `JWT_SECRET`. Never commit real credentials or secrets.

### 2. Start the application

```powershell
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

### 3. Build the JAR

```powershell
mvn clean package
```

## Deploy to Render

1. Push this repository to GitHub.
2. In Render, create a **New + → Web Service** and connect the repository.
3. Select Docker as the runtime (Render detects the included `Dockerfile`).
4. Add environment variables:
   - `MONGODB_URI` – your MongoDB Atlas connection string
   - `JWT_SECRET` – a strong Base64-encoded secret (at least 32 decoded bytes)
   - `JWT_EXPIRATION_MS` – `86400000`
5. Deploy and wait for the service to become live.
6. Test `POST /api/auth/register` using the Render service URL.

The Render service uses the port supplied by the `PORT` environment variable.

## Git workflow

- `main`: stable, working code
- `development`: integration branch
- `feature/*`: one branch per feature

Suggested feature branches:
- `feature/project-setup`
- `feature/user-model`
- `feature/user-registration`
- `feature/user-login`
- `feature/jwt-security`
- `feature/role-authorization`
- `feature/user-management`
- `feature/render-deployment`

Merge completed feature branches into `development`. Merge `development` into `main` after testing.

## Important security notes

- Passwords are stored as BCrypt hashes.
- Registration cannot assign ADMIN privileges.
- JWT and MongoDB credentials must be configured as environment variables.
- Do not commit `.env` files, database passwords, or JWT secrets.
- For production, configure appropriate CORS rules when a frontend is introduced, add rate limiting, and use a managed secret store.

## Assignment requirements planned for later phases

- Admin room management
- Dynamic room availability
- User room booking
- Booking status/history
- Backend rejection of overlapping bookings for the same room
